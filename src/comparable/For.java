package comparable;

import java.util.ArrayList;
import java.util.List;

public class For {
public static void main(String[] args) {
	List<Integer> l1=new ArrayList<Integer>();
	l1.add(10);
	l1.add(29);
	l1.add(50);
	l1.add(78);
	l1.add(23);
	l1.add(17);
	l1.add(22);
	l1.add(20);
	for (int i = 0; i <l1.size(); i++) {
		System.out.println(l1.get(i));
	}
	System.out.println("***********************");
	for(int x:l1) {
		System.out.println(x);
	}
	System.out.println("*********************");
	l1.forEach(n->System.out.println(n));
	System.out.println("******************");
	l1.forEach(System.out::println);
	System.out.println("****************");
	l1.forEach(n->{
		if(n%10==0)
			System.out.println(n);
	});
}
}
