package dailyPractice.executerframework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorDemo {

    public static void main(String[] args) {

        ExecutorService executor =
            Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 5; i++) {

            int taskId = i;

            executor.execute(() -> {
                System.out.println(
                    "Task " + taskId +
                    " executed by " +
                    Thread.currentThread().getName());
                try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
            });
        }

        executor.shutdown();
    }
}