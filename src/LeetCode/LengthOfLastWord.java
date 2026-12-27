package LeetCode;

import java.util.Arrays;
import java.util.List;

public class LengthOfLastWord {

	public static void main(String[] args) {
		LengthOfLastWord solution = new LengthOfLastWord();
        String input = "   fly me   to   the moon  ";
        int result = solution.lengthOfLastWord(input);
        System.out.println("Length of last word: " + result); // Output: 5

	}
	 public int lengthOfLastWord(String s) {
//	        int length = 0;
//
//	        for (int i = s.length() - 1; i >= 0; i--) {
//	            if (s.charAt(i) == ' ') {
//	                if (length > 0) {
//	                    break;
//	                }
//	            } else {
//	                length++;
//	            }
//	        }
//
//	        return length;
		 
		 	s=s.trim();
	        List<String> list = Arrays.asList(s.split(" "));
	        String last=list.get(list.size()-1);
	        int len = last.length();
	        return len;
	    }

}