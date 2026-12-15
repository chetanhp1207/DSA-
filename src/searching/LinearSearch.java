package searching;

public class LinearSearch {
public static void main(String[] args) {
	int[] a= {1,4,5,3,8,2,6};
	int v=8;
	for (int i = 0; i < a.length; i++) {
		if(a[i]==v) {
			System.out.println("Value found at position: "+i);
			return;
		}
		
	}
	System.out.println("Value not found");
}
}
