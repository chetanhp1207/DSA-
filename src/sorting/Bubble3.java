package sorting;

import java.util.ArrayList;
import java.util.List;

class Emp{
	private int id;
	private String name;
	private double sal;
	public Emp(int id, String name, double sal) {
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
public class Bubble3 {
public static void main(String[] args) {
	 List<Emp> l1 = new ArrayList<>();

     l1.add(new Emp(134, "sharath", 55000.78));
     l1.add(new Emp(56, "shravani", 42000.54));
     l1.add(new Emp(198, "Chetan", 68000.21));
     l1.add(new Emp(200, "manoj", 49000.99));

    
     int n = l1.size();
     for (int i = 0; i < n - 1; i++) {
         for (int j = 0; j < n - i - 1; j++) {
             if (l1.get(j).getName().compareTo(l1.get(j+1).getName())>0) {
            	 Emp temp = l1.get(j);
                 l1.set(j, l1.get(j + 1));
                 l1.set(j + 1, temp);
             }
             }
         }
     System.out.println(l1);
     }
}

