package dailyPractice.executerframework;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class BoundedThreadPool {

    public static void main(String[] args) {

        ThreadPoolExecutor executor =
                new ThreadPoolExecutor(
                        2,                      // corePoolSize
                        5,                      // maximumPoolSize
                        60, TimeUnit.SECONDS,
                        new ArrayBlockingQueue<>(3),
                        new ThreadPoolExecutor.AbortPolicy()
                );

        try {
            for (int i = 1; i <= 10; i++) {
                final int taskId = i;

                executor.submit(() -> {
                    try {
                        System.out.println(
                                "Task " + taskId + " started by "
                                        + Thread.currentThread().getName()
                        );

                        Thread.sleep(10000);

                        return "Task " + taskId + " completed";
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return "Task " + taskId + " interrupted";
                    }
                });

                System.out.println("Submitted Task " + taskId);
            }
        } catch (Exception e) {
            System.out.println("Task Rejected: " + e);
        } finally {
            executor.shutdown();
        }
    }
}