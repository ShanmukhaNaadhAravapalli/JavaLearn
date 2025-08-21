package MultiThreading;

import java.util.concurrent.*;

class Workers implements Runnable {
    private CyclicBarrier barrier;

    public Workers(CyclicBarrier barrier) {
        this.barrier = barrier;
    }

    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " reached the barrier");
            barrier.await(); // Wait for other threads
            System.out.println(Thread.currentThread().getName() + " passed the barrier");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

public class CyclicBarrierExample {
    public static void main(String[] args) {
        CyclicBarrier barrier = new CyclicBarrier(3, () ->
                System.out.println("All threads reached the barrier; barrier action executed."));
        for (int i = 0; i < 3; i++) {
            new Thread(new Workers(barrier)).start();
        }
    }
}

/*
Key Points
1) Waits for N threads to call await() before moving past the barrier.
2) Reusable (“cyclic”): Once all threads pass, the barrier resets for the next use.
3) Carrier Action: Optional task executed after all threads have reached the barrier, before letting them continue.
4) If a waiting thread is interrupted or times out, the barrier is broken for all.
 */

