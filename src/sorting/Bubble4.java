package sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Bubble4 {
public static void main(String[] args) {
	List<Integer> l1=new ArrayList<>(Arrays.asList(23,65,32,98,21,37));
	for (int i = 0; i < l1.size(); i++) {
		for (int j = 0; j < l1.size()-i-1; j++) {
			if(l1.get(j)>l1.get(j+1)) {
				int temp=l1.get(j);
				l1.set(j, l1.get(j+1));
				l1.set(j+1,temp);
			}
		}
	}
	System.out.println(l1);
}
}
