package comparable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Obj {
	String name;
	int marks;
	public Obj(String name, int marks) {
	
		this.name = name;
		this.marks = marks;
	}
	
	@Override
	public String toString() {
		return "Obj [name=" + name + ", marks=" + marks + "]";
	}

	public static void main(String[] args) {
		Obj o=new Obj("abc",35);
		Obj o1=new Obj("nmb", 27);
		Obj o2=new Obj("hba", 29);
		List<Obj> l1=new ArrayList<Obj>(Arrays.asList(o,o1,o2));
		
		Comparator<Obj> com=(a,b)->a.name.compareTo(b.name);
		System.out.println(l1);
		
		Collections.sort(l1,com);
		System.out.println(l1);
	}
	
}
