package two.dimensional.array;


public class Transpose {
	public static void main(String[] args) {
		int[][] a= {{1,2,3},{4,5,6},{7,8,9}};
		transpose(a);
		transpose1(a);
		
	}
	public static void transpose(int[][] a) {
		for (int row = 0; row < a.length; row++) {
			for (int col = 0; col < a.length; col++) {
				System.out.print(a[col][row]+" ");
			}
			System.out.println();
		}
	}
	public static void transpose1(int[][] a) {
		for (int row = 0; row < a.length; row++) {
			for (int col = row+1; col < a[row].length; col++) {
				int temp=a[row][col];
				a[row][col]=a[col][row];
				a[col][row]=temp;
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
