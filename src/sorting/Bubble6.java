package sorting;

import java.util.ArrayList;
import java.util.List;

class Emp1{
	private int id;
	private String name;
	private double sal;
	public Emp1(int id, String name, double sal) {
		this.id = id;
		this.name = name;
		this.sal = sal;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSal() {
		return sal;
	}
	public void setSal(double sal) {
		this.sal = sal;
	}
	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", sal=" + sal + "]";
	}
	
	
	
}
public class Bubble6 {
public static void main(String[] args) {
	 List<Emp1> l1 = new ArrayList<>();

     l1.add(new Emp1(134, "sharath", 55000.78));
     l1.add(new Emp1(56, "shravani", 42000.54));
     l1.add(new Emp1(198, "Chetan", 68000.21));
     l1.add(new Emp1(200, "manoj", 49000.99));

    
     int n = l1.size();
     for (int i = 0; i < n - 1; i++) {
         for (int j = 0; j < n - i - 1; j++) {
             if (l1.get(j).getId()>l1.get(j+1).getId()) {
            	 Emp1 temp = l1.get(j);
                 l1.set(j, l1.get(j + 1));
                 l1.set(j + 1, temp);
             }
             }
         }
     System.out.println(l1);
     }
}


