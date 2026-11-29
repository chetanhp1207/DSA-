package two.dimensional.array;

public class Rotateanticlockwise {
public static void main(String[] args) {
	int[][] a= {{1,2,3},{4,5,6},{7,8,9}};
	rotate(a);
	rotate1(a);
}
public static void rotate(int[][] a) {
	for (int col = a[0].length-1; col >=0; col--) {
		for (int row = 0; row < a.length; row++) {
			System.out.print(a[row][col]+" ");
		}
		System.out.println();
	}
}
public static void rotate1(int[][] a) {
	for (int row = 0; row < a.length; row++) {
		for (int col = row+1; col < a[row].length; col++) {
			int temp=a[row][col];
			a[row][col]=a[col][row];
			a[col][row]=temp;
		}
	}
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
