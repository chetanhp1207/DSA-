package recusrion;

public class print_oddsum {
	public static void main(String[] args) {
		int n=7;
//	if(n%2==0)
//			n--;
		System.out.println(print(n));
	}
	static int print(int n) {
		if(n<=0)
		return 0;
	if(n%2==0) { 
		  n=n-1;
			}

		return n+print(n-2);
	}

}
