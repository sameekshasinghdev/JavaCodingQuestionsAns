package cracckify;

public class MyLoggerTest {

	public static void main(String[] args) {
		
		Thread t1 = new Thread(() -> {
			Logger logger = Logger.getInstance();
			System.out.println(logger);
		});
		Thread t2 = new Thread(() -> {
			Logger logger = Logger.getInstance();
			System.out.println(logger);
		});
		
		t1.start();
		t2.start();
	}

}

class Logger{
	
	public static volatile Logger instance;
	
	private Logger() {
		System.out.println("Logger created");
	}

	public static Logger getInstance() {
		if(instance==null) {
			synchronized(Logger.class) {
				if(instance==null)
					instance = new Logger();
			}
			
		}
		return instance;
	}
	
	
	
}
