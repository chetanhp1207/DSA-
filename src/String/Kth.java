package String;

import java.util.PriorityQueue;

public class Kth {
public static void main(String[] args) {
	int[] a= {2,4,1,7,8,3,5};
	int k=2;
	PriorityQueue<Integer> p=new PriorityQueue<>();
	for (int i = 0; i < a.length; i++) {
		p.add(a[i]);
		if(p.size()>k) {
			p.poll();
		}
	}
	System.out.println(p.peek());
	
}
}
