package sorting;

import java.util.Arrays;

public class Bubble2 {
public static void main(String[] args) {
	String[] a= {"nam","bvc","gnd","lkb","nkn","bkl"};
	for (int i = 0; i < a.length; i++) {
		for (int j = 0; j < a.length-1-i; j++) {
			if(a[j].compareTo(a[j+1])>0){
				String temp=a[j];
				a[j]=a[j+1];
				a[j+1]=temp;
			}
		}
	}
	System.out.println(Arrays.toString(a));
}
}
