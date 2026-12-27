package dailyPractice.executerframework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class futurecancel {

	public static void main(String[] args) {
		ExecutorService executor =
			    Executors.newFixedThreadPool(1);
		Future<?> future = executor.submit(() -> {
		    try {
		        Thread.sleep(10000);
		    } catch (InterruptedException e) {
		        System.out.println("Interrupted");
		    }

		    System.out.println("Task finished");
		});

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		future.cancel(true);

	}

}
