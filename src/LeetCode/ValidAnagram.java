package LeetCode;

import java.util.HashMap;

public class ValidAnagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="aacc";
		String t="ccac";
		
		System.out.println(isAnagram(s,t));

	}

	private static boolean isAnagram(String s, String t) {
		
		if(s.length()!=t.length()) {
			return false;
		}
		HashMap<Character,Integer> map = new HashMap<Character,Integer>();
		for(char ch: s.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0)+1);
		}
		for(char c:t.toCharArray()) {
			if(!map.containsKey(c)) {
				return false;
			}
			map.put(c, map.get(c) - 1);
			if(map.getOrDefault(c, 0) ==0){
				map.remove(c);				
			}
		}
		if(map.isEmpty()) {
			return true;
		}
		return false;
	}

}
