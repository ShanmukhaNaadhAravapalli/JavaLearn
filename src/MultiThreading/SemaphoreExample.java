package MultiThreading;

import java.util.concurrent.Semaphore;

class SharedResource {
    private final Semaphore semaphore;

    public SharedResource(int permits) {
        semaphore = new Semaphore(permits); // Set number of concurrent permits allowed
    }

    public void useResource(String name) {
        try {
            semaphore.acquire(); // Request a permit
            System.out.println(name + " acquired permit and is using the resource.");
            Thread.sleep(1000);  // Simulate work
            System.out.println(name + " done using the resource.");
        } catch (InterruptedException e) {
            System.out.println(name + " was interrupted.");
        } finally {
            semaphore.release(); // Release the permit
        }
    }
}

public class SemaphoreExample {
    public static void main(String[] args) {
        final SharedResource resource = new SharedResource(2); // Only 2 threads can access at once

        Runnable task = () -> resource.useResource(Thread.currentThread().getName());

        // Start 5 threads
        for (int i = 1; i <= 5; i++) {
            new Thread(task, "Thread-" + i).start();
        }
    }
}

