package String;

public class Longest_palindrome {
public static void main(String[] args) {
	String s="abbcbbdcd";
	String word="";
	int max=0;
	for (int i = 0; i < s.length(); i++) {
		for (int j = i+1; j <=s.length(); j++) {
			String temp=s.substring(i,j);
			if(ispalindrome(temp) && temp.length()>max) {
				max=temp.length();
				word=temp;
			}
		}
	}
	System.out.println("longest palindrome substring is "+word);
}
public static boolean ispalindrome(String s) {
	int i=0,j=s.length()-1;
	while(i<j) {
		if(s.charAt(i)!=s.charAt(j))
			return false;
		i++;j--;
	}
	return true;
}
}
