package cracckify;

import java.time.LocalDate;

public class BuilderEmpMain {

	public static void main(String[] args) {
		Employees emp1 =
		        new Employees.Builder(101, "Sameeksha")
                .email("sameeksha@gmail.com")
                .department("IT")
                .designation("Backend Developer")
                .salary(2000000)
                .city("Dadri")
                .manager("Phanee")
                .joiningDate(LocalDate.now())
                .build();
		Employees emp2 = new Employees.Builder(102, "Priya")
                .department("HR")
                .salary(90000)
                .build();
System.out.println(emp1);
System.out.println(emp2);
	}

}
