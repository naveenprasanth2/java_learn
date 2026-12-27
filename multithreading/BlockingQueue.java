// package multithreading;

// import java.util.LinkedList;
// import java.util.Queue;
// import java.util.concurrent.locks.Condition;
// import java.util.concurrent.locks.ReentrantLock;

// public class BlockingQueue {
// private final int capacity;
// private final Queue<Integer> queue;
// private final ReentrantLock lock;
// private final Condition spacesAvailable;
// private final Condition itemsAvailable;

// public BlockingQueue(int capacity) {
// this.capacity = capacity;
// queue = new LinkedList<>();
// lock = new ReentrantLock();
// spacesAvailable = lock.newCondition();
// itemsAvailable = lock.newCondition();
// }

// public void add(int val) throws InterruptedException {
// lock.lock();
// try {
// while (queue.size() == capacity) {
// System.out.println("Queue is full");
// spacesAvailable.await();
// }
// System.out.println("Queue is free to add now");
// queue.add(val);
// itemsAvailable.signalAll();
// } finally {
// lock.unlock();
// }
// }

// public void remove() throws InterruptedException {
// lock.lock();
// try {
// while (queue.isEmpty()) {
// System.out.println("Queue is empty");
// itemsAvailable.await();
// }
// System.out.println("Queue has some value now");
// System.out.println(queue.poll());
// spacesAvailable.signalAll();
// } finally {
// lock.unlock();
// }
// }
// }

// class multi_thread.Producer implements Runnable {
// private final BlockingQueue queue;

// public multi_thread.Producer(BlockingQueue queue) {
// this.queue = queue;
// }

// @Override
// public void run() {
// try {
// for (int i = 1; i <= 5; i++) {
// queue.add(i);
// Thread.sleep(200);
// }
// } catch (InterruptedException e) {
// Thread.currentThread().interrupt();
// }
// }

// public static void main(String[] args) {
// BlockingQueue sharedQueue = new BlockingQueue(3);

// Thread producerThread = new Thread(new multi_thread.Producer(sharedQueue), "multi_thread.Producer");
// Thread consumerThread = new Thread(new multi_thread.Consumer(sharedQueue), "multi_thread.Consumer");

// producerThread.start();
// consumerThread.start();
// }
// }

// class multi_thread.Consumer implements Runnable {
// private final BlockingQueue queue;

// public multi_thread.Consumer(BlockingQueue queue) {
// this.queue = queue;
// }

// @Override
// public void run() {
// try {
// for (int i = 1; i <= 5; i++) {
// queue.remove();
// Thread.sleep(500);
// }
// } catch (InterruptedException e) {
// Thread.currentThread().interrupt();
// }
// }
// }