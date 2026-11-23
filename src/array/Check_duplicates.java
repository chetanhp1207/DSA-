package array;
//leetcode 217
import java.util.HashSet;

public class Check_duplicates {
public static void main(String[] args) {
	int a[]= {1,2,3,4,1};
	System.out.println(isduplicate(a));
}
static boolean isduplicate(int[] a) {
	
	HashSet<Integer> h=new HashSet<Integer>();
	for(int i=0;i<a.length;i++) {
		if(h.contains(a[i])) {
			return true;
		}
		h.add(a[i]);
	}
	return false;
}
}
