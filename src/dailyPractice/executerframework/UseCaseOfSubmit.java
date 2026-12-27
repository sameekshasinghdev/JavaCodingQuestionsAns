package dailyPractice.executerframework;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class UseCaseOfSubmit {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService executor =
			    Executors.newFixedThreadPool(2);

			Future<?> future = executor.submit(() -> {
			    System.out.println("Task executed");
			});

			System.out.println(future.get());

			executor.shutdown();

	}

}
