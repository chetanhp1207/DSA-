package array;


import java.util.HashMap;
import java.util.Map;

public class Two_sum_HM {
	public static void main(String[] args) {
		int[] a= {2,3,4,5,6,7,8,9};
		int t=10;
		//hashmap two sum
		Map<Integer, Integer> hm=new HashMap<>();
		for (int i = 0; i < a.length; i++) {
			int com=t-a[i];
			if (hm.containsKey(com)) {
				System.out.println("Values "+a[i]+" "+com);
				System.out.println("Index  "+i+" "+hm.get(com)+"\n");
			}
			hm.put(a[i],i);
		}
	}

}