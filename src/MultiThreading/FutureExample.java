package MultiThreading;
import java.util.concurrent.*;

public class FutureExample {
    public static void main(String[] args) {
        // Create an ExecutorService to run the tasks
        ExecutorService executor = Executors.newSingleThreadExecutor();

        // 1. Submit a Callable task that returns an integer
        Callable<Integer> task = () -> {
            System.out.println("Async task started...");
            TimeUnit.SECONDS.sleep(2); // Simulate long-running work
            return 123;
        };

        // The submit() method returns a Future object
        Future<Integer> future = executor.submit(task);

        // Main thread continues its work
        System.out.println("Main thread is doing other work...");

        try {
            // 2. Poll the Future to check its status
            while (!future.isDone()) {
                System.out.println("Task is not yet done...");
                TimeUnit.MILLISECONDS.sleep(500);
            }

            // 3. Get the result (this will block if not done)
            Integer result = future.get();
            System.out.println("Task finished! The result is: " + result);

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            // 4. Shut down the executor
            executor.shutdown();
        }
    }
}

