package LeetCode;

import java.util.HashMap;
import java.util.HashSet;

public class WordPattern {

	public static void main(String[] args) {
		//290. Word Pattern
		String pattern="abba";
		String s="dog cat cat dog";

		System.out.println(wordPattern(pattern,s));

	}

	public static boolean wordPattern(String pattern, String s) {
		String[] words = s.split(" ");
		if (pattern.length() != words.length) {
			return false;
		}

		HashMap<Character, String> map = new HashMap<Character, String>();
		HashSet<String> checkDup = new HashSet<String>();

		for (int i = 0; i < pattern.length(); i++) {
			char ch1 = pattern.charAt(i);
			String st= words[i];
			if (map.containsKey(ch1)) {
				if (!map.get(ch1).equals(st)) {
					return false;
				}
			} else {
				if (checkDup.contains(st)) {
					return false;
				}
				map.put(ch1, st);
				checkDup.add(st);
			}
		}
		return true;
	}

}
