package dailyPractice.executerframework;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class FutureGetTimeout {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService executor =
			    Executors.newSingleThreadExecutor();

			Future<Integer> future = executor.submit(() -> {
			    Thread.sleep(5000);
			    return 100;
			});

			try {
			    Integer result = future.get(2, TimeUnit.SECONDS);
			    System.out.println(result);
			} catch (TimeoutException e) {
			    System.out.println("Timeout occurred");
			}

			executor.shutdown();

	}

}
