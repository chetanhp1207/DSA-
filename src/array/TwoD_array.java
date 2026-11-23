package array;



public class TwoD_array {
	int[][] a;
	int row,col;

public TwoD_array(int row,int col) {
	this.row=row;
	this.col=col;
	a=new int[row][col];
	for (int i = 0; i < row; i++) {
		for (int j = 0; j < col; j++) {
			a[i][j]=Integer.MIN_VALUE;
		}
		
	}
	
}
public void insert(int i,int j,int val) {
	try {
		if(a[i][j]==Integer.MIN_VALUE) {
			a[i][j]=val;
			System.out.println("value inserted");
		}
		else
			System.out.println("value already exists ");
		
	}
	catch (ArrayIndexOutOfBoundsException e) {
		System.out.println("invalid index values");
	}
}
public void traversal() {
	for (int i = 0; i < row; i++) {
		for (int j = 0; j < col; j++) {
			if(a[i][j]!=Integer.MIN_VALUE)
				System.out.print(a[i][j]+" ");
		}
		System.out.println();
	}
}
public void search(int val) {
	for (int i = 0; i < row; i++) {
		for (int j = 0; j < col; j++) {
			if(a[i][j]==val) {
				System.out.println("value found at index"+i+" "+j);
				return;
		}
		}
	}
	System.out.println("value not found");
}
public void searchByIndex(int i,int j) {
	try {
		if(a[i][j]!=Integer.MIN_VALUE)
			System.out.println("the value at index "+i+" "+j+" is: "+a[i][j]);
		else
			System.out.println("no value found");
	}
	catch (ArrayIndexOutOfBoundsException e) {
		System.out.println("invalid index");
	}
}
public void deleteValue(int v) {
	for (int i = 0; i < row; i++) {
		for (int j = 0; j < col; j++) {
			if(a[i][j]==v) {
				a[i][j]=Integer.MIN_VALUE;
				System.out.println("value deleted");
			}
			else
				System.out.println("value not found");
		}
	}
}
public void deleteByIndex(int i,int j) {
	try {
		if(a[i][j]!=Integer.MIN_VALUE) {
			a[i][j]=Integer.MIN_VALUE;
			System.out.println("value deleted");
			
		}
		else
			System.out.println("value is not present ");
	}
	catch (ArrayIndexOutOfBoundsException e) {
		System.out.println("invalid index");
	}
}
public void delete() {
	a=null;
	System.out.println("array deleted");
}
public static void main(String[] args) {
	TwoD_array t=new TwoD_array(3,2);
	t.insert(0, 0, 10);t.insert(0, 1, 20);t.insert(1, 0, 30);t.insert(1, 1, 40);t.insert(2, 0, 50);t.insert(2, 1, 60);
	t.traversal();
	t.search(50);
	t.searchByIndex(1,1);
	t.deleteValue(20);
	t.deleteByIndex(1, 1);
	t.traversal();
	t.delete();
	}
}
