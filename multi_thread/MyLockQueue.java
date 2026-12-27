package multi_thread;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class MyLockQueue<E> {
    private final int capacity;
    private final Queue<E> queue;
    private final ReentrantLock lock;
    private final Condition notEmpty;
    private final Condition notFull;

    public MyLockQueue(int capacity) {
        if (capacity <= 0)
            throw new IllegalArgumentException("Capacity should be min of 1");
        this.capacity = capacity;
        queue = new LinkedList<>();
        lock = new ReentrantLock();
        notEmpty = lock.newCondition();
        notFull = lock.newCondition();
    }

    public void put(E val) throws InterruptedException {
        lock.lock();
        try {
            while (queue.size() == capacity) {
                System.out.println("Queue is full");
                notFull.await();
            }
            queue.add(val);
            notEmpty.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public E remove() throws InterruptedException {
        lock.lock();
        try {
            while (queue.isEmpty()) {
                System.out.println("Queue is empty");
                notEmpty.await();
            }
            E val = queue.poll();
            notFull.signalAll();
            return val;
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        MyLockQueue<Integer> queue = new MyLockQueue<>(10);
        Thread producer = new Thread(new Producer<>(queue), "multi_thread.Producer");
        Thread consumer = new Thread(new Consumer<>(queue), "multi_thread.Consumer");
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        executorService.execute(producer);
        executorService.execute(consumer);
        Thread.sleep(5000);
        executorService.shutdownNow();
    }
}

class Producer<E> implements Runnable {

    private final MyLockQueue<E> queue;
    private final Generator<E> generator;

    public Producer(MyLockQueue<E> queue) {
        generator = new Generator<E>();
        this.queue = queue;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                queue.put(generator.get());
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

}

class Consumer<E> implements Runnable {

    private final MyLockQueue<E> queue;

    public Consumer(MyLockQueue<E> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(500);
                System.out.println(queue.remove());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

}

class Generator<E> {
    @SuppressWarnings("unchecked")
    public E get() {
        return (E) Integer.valueOf(ThreadLocalRandom.current().nextInt(1, 10));
    }
}
