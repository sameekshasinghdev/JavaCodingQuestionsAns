package cracckify.designpattern.creationaldp.builder;

public class Main {

	public static void main(String[] args) {
		 Student s1 = new Student.StudentBuilder(8.5)
	                .setId(101L)
	                .setFirstName("Shruti")
	                .setLastName("Singh")
	                .setEmail("shruti@example.com")
	                .build();

	        System.out.println(s1);

	}

}
