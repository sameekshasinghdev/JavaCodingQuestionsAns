package ThirtyTenTwentySix;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JavaEightStreams {

	public static void main(String[] args) {
//		Given an integer array, find all numbers starting with digit 1 using Java 8 Streams.
		int[] arr = {10, 15, 23, 12, 45, 100, 56};
		
		System.out.println("Problem 1: "+findNumsStartingWithOneInArr(arr));
		//Problem 2: Find the second-highest distinct number in an array using Java 8 Streams.
		int[] arr1 = {10, 30, 20, 50, 40, 50};
		
		System.out.println("Problem 2: "+findSecondHighestNum(arr1));
		
		//Problem 3: Find the frequency of each character in a string.
		String str = "programming";
		System.out.println("Problem 3: "+findfreqOfEachChar(str));
		//Problem 4: Group strings by their length
		List<String> words = Arrays.asList("cat", "dog", "apple", "bat", "banana");
		
		System.out.println("Problem 4: "+groupByStringlen(words));
		//Problem 5: Find the highest-paid employee
		List<Employee> employees = Arrays.asList(
			    new Employee("Amit", "IT", 50000),
			    new Employee("Rahul", "IT", 75000),
			    new Employee("Priya", "HR", 90000),
			    new Employee("Neha", "HR", 65000),
			    new Employee("Ravi", "Finance", 80000)
			);
		
		System.out.println("Problem 5: "+findHighestPaidEmp(employees));
		//Problem 6: Sort employees by salary in descending order using Java 8 Streams.
		System.out.println("Problem 6: "+sortEmpBySalDesc(employees));
		
		//Problem 7: Flatten a list of lists using Java 8 Streams.
		List<List<Integer>> numbers = Arrays.asList(
			    Arrays.asList(1, 2, 3),
			    Arrays.asList(4, 5),
			    Arrays.asList(6, 7, 8)
			);
		System.out.println("Problem 7: "+flattenList(numbers));
		
		//Problem 8: Find the second-highest distinct salary from a list of employees using Java 8 Streams.
		
		System.out.println("Problem 8: "+findSecondHighestDisctSalary(employees));
		//Find even numbers from a list
		List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
		System.out.println("Find even numbers from a list :"+evenNumbers(nums));
		System.out.println("Find numbers starting with digit 1 :"+numsStartingWithOne(arr));
		List<Integer> nums1 = Arrays.asList(4, 2, 4, 3, 2, 1, 3);
		System.out.println("Remove duplicate numbers while preserving order: "+rmvDuplicates(nums1));
		int[] arr3 = {10, 30, 50, 20, 50, 40};
		System.out.println("Find the second-highest distinct number: "+secondHighestDistNum(arr3));
		String s = "banana";
		System.out.println("Count the frequency of each character: "+countFreqOfChar(s));
		String s1="swiss";
		System.out.println("Find the first non-repeating character: "+firstNonRepChar(s1));
		int[] arr4 = {1, 2, 3, 2, 4, 3, 5, 1};
		System.out.println("Find duplicate elements from an array"+duplicateElemIntArr(arr4));
		
		System.out.println("Group strings by their length: "+grpByLen(words));
		
		System.out.println("Flatten a list of lists: "+flatList(numbers));
		System.out.println("Group employees by department: "+grpByDep(employees));
		
		System.out.println("Find the highest-paid employee in each department: "+highestPaidInEachDep(employees));
		System.out.println("Calculate average salary by department: "+averageSalaryByDepartment(employees));
		System.out.println("Find the top 3 highest-paid employees: "+threeHighestPaidEmp(employees));
		
		
		Optional<String> name = Optional.ofNullable(null);

		String result = name.orElse(getDefault());

		System.out.println(result);

		List<String> names = Arrays.asList(
			    "Java", "Spring", "Kafka"
			);

			Stream<String> stream = names.stream().filter(t -> t.length() > 4);

			stream.forEach(System.out::println);

			stream.forEach(System.out::println);
		
	}
	public static String getDefault() {
	    System.out.println("Default method called");
	    return "Java";
	}
	private static List<Employee> threeHighestPaidEmp(List<Employee> employees) {
		return employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(3).toList();
	}

	private static Map<String, Double> averageSalaryByDepartment(List<Employee> employees) {
		return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)));
	}

	private static Map<String, Optional<Employee>> highestPaidInEachDep(List<Employee> employees) {
		return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
	}

	private static Map<String, List<Employee>> grpByDep(List<Employee> employees) {
		return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
	}

	private static List<Integer> flatList(List<List<Integer>> numbers) {
		return numbers.stream().flatMap(list->list.stream()).toList();
	}

	private static Map<Integer,List<String>> grpByLen(List<String> words) {
		return words.stream().collect(Collectors.groupingBy(s->s.length()));
	}

	private static LinkedHashSet<Integer> duplicateElemIntArr(int[] arr4) {
		HashSet<Integer>seen = new LinkedHashSet<Integer>();
		return Arrays.stream(arr4).boxed().filter(i->!seen.add(i)).collect(Collectors.toCollection(LinkedHashSet::new));
	}

	private static Character firstNonRepChar(String s1) {
		return s1.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
				.entrySet().stream().filter(entry-> entry.getValue()==1).map(entry->entry.getKey()).findFirst().orElse(null);
	}

	private static Map<Character,Long> countFreqOfChar(String s) {
		return s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
	}

	private static int secondHighestDistNum(int[] arr3) {
		return Arrays.stream(arr3).boxed().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow(()-> new IllegalArgumentException("No second higest found."));
	}

	private static List<Integer> rmvDuplicates(List<Integer> nums1) {
		
		return nums1.stream().distinct().toList();
	}

	private static List<Integer> numsStartingWithOne(int[] arr) {
		
		return Arrays.stream(arr).boxed().filter(i->String.valueOf(i).startsWith("1")).collect(Collectors.toList());
	}

	private static List<Integer> evenNumbers(List<Integer> nums) {
		
		return nums.stream().filter(i->i%2==0).toList();
	}

	private static Double findSecondHighestDisctSalary(List<Employee> employees) {
		return employees.stream()
				.map(Employee::getSalary)
				.distinct()
				.sorted(Comparator.reverseOrder())
				.skip(1).findFirst().orElse(null);
	}

	private static List<Integer> flattenList(List<List<Integer>> numbers) {
		return numbers.stream().flatMap(list->list.stream()).collect(Collectors.toList());
	}

	private static List<Employee> sortEmpBySalDesc(List<Employee> employees) {
		
		return employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
				.collect(Collectors.toList());
	}

	private static Employee findHighestPaidEmp(List<Employee> employees) {
		
		return employees.stream()
				.max(Comparator.comparingDouble(e->e.getSalary()))
				.orElseThrow(()-> new IllegalArgumentException("No highest found"));
	}

	private static Map<Integer, List<String>> groupByStringlen(List<String> words) {
		
		return words.stream().collect(Collectors.groupingBy(String::length,LinkedHashMap::new,Collectors.toList()));
	}

	private static Map<Character,Long> findfreqOfEachChar(String str) {
		
		return str.chars().mapToObj(c->(char)c)
				.collect(Collectors
						.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
	}

	private static int findSecondHighestNum(int[] arr1) {
		
		 if (arr1 == null || arr1.length < 2) {
		        throw new IllegalArgumentException("Invalid array");
		    }
		return Arrays.stream(arr1).boxed().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow(() ->
            new IllegalArgumentException(
                "Second highest distinct number not found"));
	}

	private static List<Integer> findNumsStartingWithOneInArr(int[] arr) {
		// TODO Auto-generated method stub
		return Arrays.stream(arr).boxed()
				.filter(i->String.valueOf(i)
						.startsWith("1"))
				.map(i->i).collect(Collectors.toList());
	}

}
