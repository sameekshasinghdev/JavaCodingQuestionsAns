package dailyPractice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TwentyFourNovTwentySix {

	public static void main(String[] args) {
		List<Integer> numbers =Arrays.asList(10, 20, 30, 20, 40, 40, 50);
		System.out.println("1. Find all duplicate elements using Java 8 Streams.: "+duplicateEl(numbers));
		List<Integer> numbers1 = Arrays.asList(10, 50, 30, 50, 40, 20);
		System.out.println("2. Find the second-highest distinct number from the given list.: "+secondHighestDistNum(numbers1));
		String str = "swiss";
		System.out.println("Find the first non-repeating character in a String using Streams: "+findFirstNonRepChar(str));
		String str1 = "programming";
		System.out.println("Find the frequency of each character using Java 8 Streams: "+freqOfEachElement(str1));
		List<Integer> numbers2 = Arrays.asList(10, 21, 13, 45, 100, 18, 91, 1, 56);
		System.out.println("Numbers starting with 1: "+numbersStartingWithOne(numbers2));
		
		List<Employee> employees = Arrays.asList(new Employee(1, "Amit", "IT", 50000, 28),
				new Employee(2, "Neha", "HR", 40000, 25), new Employee(3, "Rahul", "IT", 70000, 32),
				new Employee(4, "Priya", "Finance", 65000, 29), new Employee(5, "Ankit", "IT", 70000, 30),
				new Employee(6, "Sneha", "HR", 55000, 27));
		
		System.out.println("group employees by their department using Streams: "+groupByDepartment(employees));
		
		System.out.println("Find the highest-paid employee in each department using Streams.: "+highestPaidEmployee(employees));
		
		System.out.println("Sort employees by multiple fields: "+sortEmployeeSalAndName(employees));
		
		System.out.println();
	}

	private static List<Employee> sortEmployeeSalAndName(List<Employee> employees) {
		return employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed().thenComparing(Employee::getName)).collect(Collectors.toList());
	}

	private static Map<String, Optional<Employee>> highestPaidEmployee(List<Employee> employees) {
		
		return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
	}

	private static Map<String, List<Employee>> groupByDepartment(List<Employee> employees) {
		//return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.mapping(Employee::getName, Collectors.toList())));
		return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
	}

	private static List<Integer> numbersStartingWithOne(List<Integer> numbers2) {
		return numbers2.stream().filter(i->String.valueOf(i).startsWith("1")).toList();
	}

	private static Map<Character, Long> freqOfEachElement(String str1) {
		return str1.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
	}

	private static Character findFirstNonRepChar(String str) {
		
		return str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting())).entrySet().stream().filter(e->e.getValue()==1).map(Map.Entry::getKey).findFirst().orElseThrow(()-> new IllegalArgumentException("No non repeating found"));
	}

	private static Integer secondHighestDistNum(List<Integer> numbers1) {
		
		return numbers1.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow(()-> new IllegalArgumentException("No second highest element"));
	}

	private static List<Integer> duplicateEl(List<Integer> numbers) {

		Set<Integer> seen = new HashSet<>();
		return numbers.stream().filter(i->!seen.add(i)).distinct().collect(Collectors.toList());
	}

}
