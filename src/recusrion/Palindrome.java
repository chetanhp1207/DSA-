package recusrion;

public class Palindrome {
public static void main(String[] args) {
	String s="level";
	if(isPal(s,0,s.length()-1))
		System.out.println("Palindrome");
	else
		System.out.println("Not palindrome");
}
static boolean isPal(String s,int i,int j ) {
	if(i>=j)
		return true;
	if(s.charAt(i)!=s.charAt(j))
		return false;
	return isPal(s,i+1,j-1);
}
}
