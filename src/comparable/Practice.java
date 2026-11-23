package comparable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Practice {
public static void main(String[] args) {
	List<Integer> l1=new ArrayList<Integer>(Arrays.asList(23,12,45,71,18));
	Collections.sort(l1);
	System.out.println(l1);
	
	Comparator<Integer> com=(a,b)->a%10>b%10 ? 1:-1;
	
	Collections.sort(l1,com);
	System.out.println(l1);
	
}
}
