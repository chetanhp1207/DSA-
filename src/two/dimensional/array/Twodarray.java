package two.dimensional.array;


public class Twodarray {
	
	static int[][] ar= {{1,2,3},{4,5,6},{7,8,9}};
public static void main(String[] args) {
	System.out.println("Traversal using for loop:");
	traversal();
	System.out.println("Traversal using for each loop");
	traversal1();
	System.out.println("Print diagonal elements:");
	printDiagonal();
	System.out.println("Print diagonal elements for each");
	printDiagonal1();
	System.out.println("print diagonal elements single for loop");
	printDiagonal2();
	System.out.println("Print anti diagonal elements:");
	printAntiDiagonal();
	System.out.println("Print anti diagonal elements for each");
	printAntiDiagonal1();
	System.out.println("print anti diagonal elements single for loop");
	printAntiDiagonal2();
	System.out.println("Sum of all elements of array:");
	sum();
	System.out.println("Odd elements in array:");
	odd();
	System.out.println("Even elemenmts in array:");
	even();
	System.out.println("sum of diagonal elements :");
	sumDiagonal();
	System.out.println("Sum of anti diagonal elements:");
	sumAntiDiagonal();
	System.out.println("sum of elements in row:");
	rowSum();
	System.out.println("sum of elements in column:");
	colSum();
	
}
public static void traversal() {
	for (int i = 0; i < ar.length; i++) {
		for (int j = 0; j < ar[i].length; j++) {
			System.out.print(ar[i][j]+" ");
		}
		System.out.println();
	}
}
public static void traversal1() {
	for(int[] r:ar) {
		for(int c:r) {
			System.out.print(c+" ");
		}
		System.out.println();
	}
}
public static void printDiagonal() {
	for(int i=0;i<ar.length;i++) {
		for (int j = 0; j < ar[i].length; j++) {
			if(i==j)
				System.out.println(ar[i][j]);
		}
	}
}
public static void printDiagonal1() {
	int i=0;
	for(int[] row:ar) {
		System.out.println(row[i]);
		i++;
	}
}
public static void printDiagonal2() {
	for (int i = 0; i < ar.length; i++) {
		System.out.println(ar[i][i]);
	}
}
public static void printAntiDiagonal() {
	for (int i = 0; i < ar.length; i++) {
		for (int j = 0; j < ar[i].length; j++) {
			if(i+j==ar.length-1)
				System.out.println(ar[i][j]);
		}
	}
}
public static void printAntiDiagonal1() {
	for (int i = 0; i < ar.length; i++) {
		System.out.println(ar[i][ar.length-1-i]);
	}
}
public static void printAntiDiagonal2() {
	int i=0;
	for(int[] row:ar) {
		System.out.println(row[ar.length-i-1]);
		i++;
	}
}
public static void  sum() {
	int sum=0;
	for (int i = 0; i < ar.length; i++) {
		for (int j = 0; j < ar[i].length; j++) {
			sum+=ar[i][j];
		}
	}
	System.out.println(sum);
}
public static void odd() {
	for (int i = 0; i < ar.length; i++) {
		for (int j = 0; j < ar[i].length; j++) {
			if(ar[i][j]%2!=0)
				System.out.println(ar[i][j]);
		}
	}
	
}
public static void even() {
	
	for (int i = 0; i < ar.length; i++) {
		for (int j = 0; j < ar[i].length; j++) {
			if(ar[i][j]%2==0)
				System.out.println(ar[i][j]);
		}
	}
}
public static void sumDiagonal() {
	int sum=0;
	for (int i = 0; i < ar.length; i++) {
		sum+=ar[i][i];
	}
	System.out.println(sum);
}
public static void sumAntiDiagonal() {
	int sum=0;
	for (int i = 0; i < ar.length; i++) {
		sum+=ar[i][ar.length-1-i];
	}
	System.out.println(sum);
}
public static void rowSum() {
    for (int i = 0; i < ar.length; i++) {
        int sum = 0;
        for (int j = 0; j < ar[i].length; j++) {
            sum += ar[i][j];
        }
        System.out.println("Row " + i + " sum = " + sum);
    }
}
public static void colSum() {
    for (int j = 0; j < ar[0].length; j++) {
        int sum = 0;
        for (int i = 0; i < ar.length; i++) {
            sum += ar[i][j];
        }
        System.out.println("Column " + j + " sum = " + sum);
    }
}
}
