package array;
//leetcode 219
import java.util.HashSet;
import java.util.Set;

public class Check_duplicate2 {
public static void main(String[] args) {
	int a[]= {1,2,3,1};
	int k=3;
	System.out.println(isduplicate(a,k));
}
static boolean isduplicate(int[] a,int k) {
	
	Set<Integer> s=new HashSet<Integer>();
	for(int i=0;i<a.length;i++) {
		if(s.contains(a[i])) {
			return true;
				}
		s.add(a[i]);
		if(s.size()>k)
		s.remove(a[i]);

	}
	return false;
	}
}
