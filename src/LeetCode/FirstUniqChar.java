package LeetCode;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FirstUniqChar {

	public static void main(String[] args) {
		//387. First Unique Character in a String
		String  s = "leetcode";
		
		System.out.println(firstUniqChar(s));
	}

	private static int firstUniqChar(String s) {
		
		Map<Character, Long>freq= s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		return IntStream.range(0, s.length()).filter(i->freq.get(s.charAt(i))==1).findFirst().orElse(-1);
	}

}
