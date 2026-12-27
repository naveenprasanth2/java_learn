package multi_thread;

import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;

public class MyBlockingQueue<E> {

    private final int capacity;
    private final Queue<E> queue;

    public MyBlockingQueue(int capacity) {
        this.capacity = capacity;
        queue = new LinkedList<>();
    }

    public synchronized void put(E val) throws InterruptedException {
        if (capacity <= 0) throw new IllegalArgumentException("Queue should have min size of one");
        Objects.requireNonNull(val);
        while (queue.size() == capacity) {
            wait();
        }
        queue.add(val);
        notifyAll();
    }

    public synchronized E get() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        E val = queue.poll();
        notifyAll();
        return val;
    }
}
