package two.dimensional.array;

public class Rotateclockwise {
public static void main(String[] args) {
	int[][] a= {{1,2,3},{4,5,6},{7,8,9}};
	rotate(a);
	rotate1(a);
}
public static void rotate(int[][] a) {
	for (int r = 0; r < a.length; r++) {
		for (int c = a[r].length-1; c >=0; c--) {
			System.out.print(a[c][r]+" ");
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
	for (int i = 0; i < a.length; i++) {
		int left=0,right=a[0].length-1;
		while(left<right) {
			int temp=a[i][left];
			a[i][left]=a[i][right];
			a[i][right]=temp;
			left++;right--;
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
