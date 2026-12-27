package dailyPractice;

import java.util.ArrayList;
import java.util.List;

public class ElevenTwelveTwentySix {

	public static void main(String[] args) {
//		String str = "Java";
//
//		str.concat(" Developer");
//
//		System.out.println(str);
//
//		str = str.concat(" Developer");
//
//		System.out.println(str);

		List<String> list = new ArrayList<>();
		list.add("Java");

		Employeee emp = new Employeee(101, "Sameeksha", list);

		list.add("Kafka");

		System.out.println(emp.getSkills());
	}

}

