package ThirtyTenTwentySix;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class practice1 {

	public static void main(String[] args) {
		//Find the first non-repeating character in a string using Java 8
		
		String s="swiss";
		System.out.println(findFirstNonRepeatingChar(s));
		
		//Write a Java 8 program to find duplicate elements in an integer array using Streams.
		int[] arr = {1, 2, 3, 4, 2, 5, 3, 6, 1};
		System.out.println(toFindDuplicates(arr));

	}

	private static Set<Integer> toFindDuplicates(int[] arr) {
		if(arr==null || arr.length==0) {
			return Collections.emptySet();
		}
		
		Set<Integer> set = new HashSet<>();
//		return Arrays.stream(arr).filter(i-> !set.add(i)).boxed().collect(Collectors.toSet());
		return Arrays.stream(arr).
				filter(i-> !set.add(i))
				.boxed()
				.collect(Collectors.toCollection(LinkedHashSet::new));
		
		
	}

	private static char findFirstNonRepeatingChar(String s) {
		if(s.length()==0 || s==null) return ' ';
		
//		s=s.toLowerCase();
//		Map<Character,Integer> freq = new LinkedHashMap<Character,Integer>();
//		
//		for(char ch:s.toCharArray()) {
//			freq.put(ch, freq.getOrDefault(ch, 0)+1);
//		}
//		
//		for(char c: s.toCharArray()) {
//			if(freq.get(c)==1) {
//				return c;
//			}
//		}
		
//		Map<Character,Long>freq = s.chars()
//									.mapToObj(c->(char)c)
//									.collect(Collectors.groupingBy(
//											Function.identity(),
//											LinkedHashMap::new,
//											Collectors.counting()
//											));
		
		Character ch=s.chars()
				.mapToObj(c->(char)c)
				.collect(Collectors.groupingBy(
						Function.identity(),
						LinkedHashMap::new,
						Collectors.counting()
						)).entrySet().stream()
				.filter(i->i.getValue()==1)
				.map(Map.Entry::getKey)
				.findFirst()
				.orElse(' ');
		return ch;
	}

}
