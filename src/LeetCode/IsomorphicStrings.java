package LeetCode;

import java.util.HashMap;
import java.util.HashSet;

public class IsomorphicStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="bbbaaaba";
		String t= "aaabbbba";
		
		System.out.println(isIsomorphic(s,t));
	}
	    public static boolean isIsomorphic(String s, String t) {
	    	
	    	if(s.length()!=t.length()) {
	    		return false;
	    	}
	    	
	    	HashMap<Character,Character> map = new HashMap<Character,Character>();
	    	HashSet<Character> checkDup = new HashSet<Character>();
	    	
	    	for(int i=0; i<s.length();i++) {
	    		char ch1 = s.charAt(i);
	    		char ch2= t.charAt(i);
	    		if(map.containsKey(ch1)) {
	    			if(map.get(ch1)!=ch2) {
	    				return false;
	    			}
	    		}
	    		else{
	    			if(checkDup.contains(ch2)) {
	    				return false;
	    			}
	    			map.put(ch1, ch2);
	    			checkDup.add(ch2);
	    		}
	    	}
	    	return true;
	    	
//	        int[] freq1 = new int[26];
//	        int[] freq2 = new int[26];
//	        for (char ch : s.toCharArray()) {
//	            freq1[ch - 'a']++;
//	        }
//
//	        for (char ch : t.toCharArray()) {
//	            freq2[ch - 'a']++;
//	        }
//	        
//	        return Arrays.equals(freq1, freq2);


	    }
	

}
