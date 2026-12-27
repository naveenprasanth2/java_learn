import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class BlockingQueue2 {
    private final int capacity;
    private final Queue<Integer> queue;
    private final ReentrantLock lock;
    private final Condition spacesAvailable;
    private final Condition itemsAavilable;

    public BlockingQueue2(int capacity) {
        this.capacity = capacity;
        queue = new LinkedList<>();
        lock = new ReentrantLock();
        spacesAvailable = lock.newCondition();
        itemsAavilable = lock.newCondition();
    }

    public void add(int val) throws InterruptedException {
        lock.lock();
        try {
            while (queue.size() == capacity) {
                System.out.println("Queue is full");
                spacesAvailable.await();
            }
            queue.add(val);
            itemsAavilable.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public void remove() throws InterruptedException {
        lock.lock();
        try {
            while (queue.isEmpty()) {
                System.out.println("Queue is empty");
                itemsAavilable.await();
            }
            System.out.println(queue.poll());
            spacesAvailable.signalAll();
        } finally {
            lock.unlock();
        }
    }

    private static class Producer implements Runnable {
        private final BlockingQueue2 queue2;

        public Producer(BlockingQueue2 queue2) {
            this.queue2 = queue2;
        }

        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    queue2.add(ThreadLocalRandom.current().nextInt(1, 10));
                    Thread.sleep(100);
                } catch (InterruptedException _) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    private static class Consumer implements Runnable {
        private final BlockingQueue2 queue2;

        public Consumer(BlockingQueue2 queue2) {
            this.queue2 = queue2;
        }

        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    queue2.remove();
                    Thread.sleep(500);
                } catch (InterruptedException _) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public static void main(String[] args) {
        BlockingQueue2 queue2 = new BlockingQueue2(10);
        Thread producer = new Thread(new Producer(queue2), "multi_thread.Producer");
        Thread consumer = new Thread(new Consumer(queue2), "multi_thread.Consumer");
        producer.start();
        consumer.start();
    }
}