package MultiThreading;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorFixed {
    public static void main(String[] args)  {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        // Submit tasks for execution
        executorService.submit(() -> {
            System.out.println("Task 1 executing");
        });

        executorService.submit(() -> {
            System.out.println("Task 2 executing");
        });

        // Shutdown the executor service
        executorService.shutdown();
    }
}
