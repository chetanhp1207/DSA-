package two.dimensional.array;

public class Rowreverse {
public static void main(String[] args) {
	int[][] a= {{1,2,3},{4,5,6},{7,8,9}};
	rowReverse(a);
	rowReverse1(a);
}
public static void rowReverse(int[][] a) {
	System.out.println("does not affect original array");
	for (int i = 0; i < a.length; i++) {
		for (int j = a[i].length-1; j >=0; j--) {
			System.out.print(a[i][j]+" ");
		}
		System.out.println();
	}
}
public static void rowReverse1(int[][] a) {
	System.out.println("effect original array");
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
