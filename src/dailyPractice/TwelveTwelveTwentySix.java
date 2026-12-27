package dailyPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TwelveTwelveTwentySix {

	public static void main(String[] args) {
//		String s1 = new String("Java");
//		String s2 = new String("Java");
//
//		StringBuilder sb1 = new StringBuilder("Java");
//		StringBuilder sb2 = new StringBuilder("Java");
//
//		System.out.println(s1 == s2);
//		System.out.println(s1.equals(s2));
//
//		System.out.println(sb1 == sb2);
//		System.out.println(sb1.equals(sb2));
//
//		System.out.println(sb1.toString().equals(sb2.toString()));
//		Employeeee e1 = new Employeeee(101, "Sameeksha");
//		Employeeee e2 = new Employeeee(101, "Sameeksha");
//		Employeeee e3 = new Employeeee(102,"Priyal");
//
//		Set<Employeeee> set = new HashSet<>();
//
//		set.add(e1);
//		set.add(e2);
//		set.add(e3);
//
//		System.out.println(e1 == e2);
//		System.out.println(e1.equals(e2));
//		System.out.println(set.size());
		
		
		Map<Employeeee, String> map = new HashMap<>();

		Employeeee e1 = new Employeeee(101);

		map.put(e1, "Sameeksha");

		e1.id = 102;
//
//		System.out.println(map.get(e1));
//		System.out.println(map.containsKey(e1));
//		System.out.println(map.size());
//		System.out.println(map.get(new Employeeee(101)));
		

		map.put(e1, "Priya");

		System.out.println(map.size());

		System.out.println(map.get(e1));

		e1.id = 101;

		System.out.println(map.get(e1));
//		System.out.println(map.containsValue("Sameeksha"));
		System.out.println(map.size());
		
		List<Integer> list = new ArrayList<>(
		        Arrays.asList(1, 2, 3, 4, 5));

		for (Integer number : list) {

		    if (number == 3) {
		        list.remove(number);
		    }
		}

		System.out.println(list);
	}

}
