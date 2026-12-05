package array;


import java.util.Arrays;

public class Two_sum_twop {
	public static void main(String[] args) {
		//two pointerr
	int[] a= {2,3,4,5,6,7,8,9};
	int t=10;
		 Arrays.sort(a);
		int i=0,j=a.length-1;
		while(i<j) {
			int sum=a[i]+a[j];
			if (sum==t) {
				System.out.println(a[i]+" "+a[j]);
				i++;j--;
			} else if(sum<t){
				i++;
			}else {
				j--;
			}
		}
		
	}
}