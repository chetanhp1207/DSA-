package two.dimensional.array;

public class Columnreverse {
public static void main(String[] args) {
	int[][] a= {{1,2,3},{4,5,6},{7,8,9}};
	reverseCol(a);
	reverseCol1(a);
}
public static void reverseCol(int[][] a) {
	for (int row = a.length-1; row >=0; row--) {
		for (int col = 0; col < a[row].length; col++) {
			System.out.print(a[row][col]+" ");
		}
		System.out.println();
	}
}
public static void reverseCol1(int[][] a) {
	System.out.println("effect the array");
	for (int col = 0; col < a[0].length; col++) {
		int top=0,bottom=a.length-1;
		while(top<bottom) {
			int temp=a[top][col];
			a[top][col]=a[bottom][col];
			a[bottom][col]=temp;
			top++;bottom--;
		}
	}
	for (int i = 0; i < a.length; i++) {
		for (int j = 0; j < a[i].length; j++) {
			System.out.print(a[i][j]+" ");
		}
		System.out.println();
	}
}
}
