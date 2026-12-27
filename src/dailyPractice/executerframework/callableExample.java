package dailyPractice.executerframework;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class callableExample {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService executor =
			    Executors.newFixedThreadPool(2);

			Callable<Integer> task = () -> {
			    Thread.sleep(3000);
			    return 200;
			};

			Future<Integer> future = executor.submit(task);

			System.out.println("A");

			Integer result = future.get();

			System.out.println(result);
			System.out.println("B");

			executor.shutdown();

	}

}
