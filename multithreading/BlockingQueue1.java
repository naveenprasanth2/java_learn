// package multithreading;

// import java.util.LinkedList;
// import java.util.Queue;
// import java.util.concurrent.ThreadLocalRandom;
// import java.util.concurrent.locks.Condition;
// import java.util.concurrent.locks.ReentrantLock;

// public class BlockingQueue1 {
// private final int capacity;
// private final Queue<Integer> queue;
// private final ReentrantLock lock;
// private final Condition spacesAvailable;
// private final Condition itemsAvailable;

// public BlockingQueue1(int capacity) {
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
// spacesAvailable.await();
// }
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
// itemsAvailable.await();
// }
// System.out.println(queue.poll());
// spacesAvailable.signalAll();
// } finally {
// lock.unlock();
// }
// }
// }

// class multi_thread.Producer implements Runnable {
// private final BlockingQueue1 queue;

// public multi_thread.Producer(BlockingQueue1 queue) {
// this.queue = queue;
// }

// @Override
// public void run() {
// while (!Thread.currentThread().isInterrupted()) {
// try {
// queue.add(ThreadLocalRandom.current().nextInt(10, 20));
// Thread.sleep(100);
// } catch (InterruptedException _) {
// Thread.currentThread().interrupt();
// }
// }
// }
// }

// class multi_thread.Consumer implements Runnable {
// private final BlockingQueue1 queue;

// public multi_thread.Consumer(BlockingQueue1 queue) {
// this.queue = queue;
// }

// @Override
// public void run() {
// while (!Thread.currentThread().isInterrupted()) {
// try {
// queue.remove();
// Thread.sleep(500);
// } catch (InterruptedException _) {
// Thread.currentThread().interrupt();
// }
// }
// }

// }

// class Main {

// public static void main(String[] args) {
// BlockingQueue1 sharedQueue = new BlockingQueue1(5);
// Thread producer = new Thread(new multi_thread.Producer(sharedQueue), "multi_thread.Producer");
// Thread consumer = new Thread(new multi_thread.Consumer(sharedQueue), "multi_thread.Consumer");
// producer.start();
// consumer.start();
// }
// }