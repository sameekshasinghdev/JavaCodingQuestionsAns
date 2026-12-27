package dailyPractice.executerframework;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecuterServiceShutdown {

	public static void main(String[] args) {
		ExecutorService executor = Executors.newFixedThreadPool(2);

			for (int i = 1; i <= 5; i++) {
			    final int taskId = i;

			    executor.submit(() -> {
			        try {
			            Thread.sleep(10000);
			            System.out.println(
			                "Task " + taskId + " completed"
			            );
			        } catch (InterruptedException e) {
			            System.out.println(
			                "Task " + taskId + " interrupted"
			            );
			            Thread.currentThread().interrupt();
			        }
			    });
			}

			//executor.shutdownNow();
			List<Runnable> pendingTasks = executor.shutdownNow();

			System.out.println(pendingTasks.size());

	}

}
