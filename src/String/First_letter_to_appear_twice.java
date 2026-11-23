package String;

import java.util.HashSet;

//leetcode 2351
public class First_letter_to_appear_twice {
	public static void main(String[] args) {
		String s="abccbaacz";
		System.out.println(first(s));
	}
	public static char first(String s) {

		 HashSet<Character> hs=new HashSet<Character>();

	        for (int i = 0; i < s.length(); i++) {
	            char ch = s.charAt(i);

	            if (hs.contains(ch)) {
	                return ch;
	            }

	            hs.add(ch);
	        }

	        return ' ';
}
}