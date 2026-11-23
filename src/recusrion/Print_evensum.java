package recusrion;

public class Print_evensum {
public static void main(String[] args) {
	int n=0;
//		if(n%2==0)
			System.out.println(print(n));
	
}
//static int print(int n) {
//	if(n<=0)
//	return 0;
//	if(n%2!=0) { 
//	  n=n-1;
//		}
//
//	return (n)+print(n-2);
//}

static int print(int n) {
	if(n>=7)
		return 0;
	return n+print(n+2);
}
}

