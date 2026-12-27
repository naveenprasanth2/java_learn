package multi_thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;

public class LatchTest {
    static void main() {
        MyCountDownLatch latch = new MyCountDownLatch(4);
        Runnable t1 = new MyTask(latch);
        Runnable t2 = new MyTask(latch);
        Runnable t3 = new MyTask(latch);
        Runnable t4 = new MyTask(latch);
        try (ExecutorService service = Executors.newFixedThreadPool(2)) {
            service.execute(t1);
            service.execute(t2);
            service.execute(t3);
            service.execute(t4);
        }
        latch.await();
        System.out.println("All good");
    }
}


class MyTask implements Runnable {
    private final MyCountDownLatch latch;

    public MyTask(MyCountDownLatch latch) {
        this.latch = latch;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(ThreadLocalRandom.current().nextInt(2000, 5000));
        } catch (InterruptedException _) {
            Thread.currentThread().interrupt();
        } finally {
            latch.countDown();
            System.out.println("Latch broken and only " + latch.getCount() + " pending");
        }
    }
}