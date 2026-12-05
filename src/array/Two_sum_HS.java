package array;


import java.util.HashSet;

public class Two_sum_HS {
	public static void main(String[] args) {
		int[] a= {2,3,4,5,6,7,8,9};
		int t=10;
		
			HashSet<Integer> h=new HashSet<>();
			for (int i = 0; i < a.length; i++) {
				int com=t-a[i];
				if (h.contains(com)) {
					System.out.println(a[i]+" "+com);
				}
				h.add(a[i]);
			}
		}
	

}