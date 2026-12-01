package sorting;

import java.util.Arrays;

public class Insertion_sort {
public static void main(String[] args) {
	int a[]= {34,65,82,12,33,28,90,45};
	System.out.println(Arrays.toString(a));
	for (int i = 1; i < a.length; i++) {
		int key=a[i];
		int j=i-1;
		while(j>=0 && a[j]>key) {
			a[j+1]=a[j];
			j--;
		}
		a[j+1]=key;
	}
	System.out.println("Array after sorting"+Arrays.toString(a));
}
}
