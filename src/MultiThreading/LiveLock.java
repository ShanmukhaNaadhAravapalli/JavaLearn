package MultiThreading;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LiveLock {
    private static final Lock lockA = new ReentrantLock();
    private static final Lock lockB = new ReentrantLock();

    public static void main(String[] args) {
        Thread threadA = new Thread(() -> {
            try {
                // Thread A tries to get Lock A
                while (true) {
                    lockA.lock();
                    System.out.println("Thread A acquired Lock A.");
                    if (lockB.tryLock(100, TimeUnit.MILLISECONDS)) {
                        System.out.println("Thread A acquired Lock B.");
                        // Critical section
                        lockB.unlock();
                        lockA.unlock();
                        System.out.println("Thread A finished.");
                        break;
                    } else {
                        System.out.println("Thread A failed to acquire Lock B. Releasing Lock A.");
                        lockA.unlock(); // Release Lock A and try again
                        Thread.yield(); // Be "polite" and yield to other threads
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread threadB = new Thread(() -> {
            try {
                // Thread B tries to get Lock B
                while (true) {
                    lockB.lock();
                    System.out.println("Thread B acquired Lock B.");
                    if (lockA.tryLock(100, TimeUnit.MILLISECONDS)) {
                        System.out.println("Thread B acquired Lock A.");
                        // Critical section
                        lockA.unlock();
                        lockB.unlock();
                        System.out.println("Thread B finished.");
                        break;
                    } else {
                        System.out.println("Thread B failed to acquire Lock A. Releasing Lock B.");
                        lockB.unlock(); // Release Lock B and try again
                        Thread.yield(); // Be "polite" and yield
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        threadA.start();
        threadB.start();
    }
}
