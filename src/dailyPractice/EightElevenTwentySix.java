package dailyPractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EightElevenTwentySix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {10, 23, 145, 67, 189, 12, 90};
		System.out.println(startingWithOne(arr));

	}

	private static List<Integer> startingWithOne(int[] arr) {
		// TODO Auto-generated method stub
		return Arrays.stream(arr).boxed().filter(i->String.valueOf(i).startsWith("1")).collect(Collectors.toList());
	}

}
