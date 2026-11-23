package array;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

class Emp4{
	private int id;
	private int name;
	private double sal;
	private String desig;
	private int exp;
	private String loc;
	private String gender;
	public Emp4(int id, int name, double sal, String desig, int exp, String loc, String gender) {
		
		this.id = id;
		this.name = name;
		this.sal = sal;
		this.desig = desig;
		this.exp = exp;
		this.loc = loc;
		this.gender = gender;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getName() {
		return name;
	}
	public void setName(int name) {
		this.name = name;
	}
	public double getSal() {
		return sal;
	}
	public void setSal(double sal) {
		this.sal = sal;
	}
	public String getDesig() {
		return desig;
	}
	public void setDesig(String desig) {
		this.desig = desig;
	}
	public int getExp() {
		return exp;
	}
	public void setExp(int exp) {
		this.exp = exp;
	}
	public String getLoc() {
		return loc;
	}
	public void setLoc(String loc) {
		this.loc = loc;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	@Override
	public String toString() {
		return "Emp4 [id=" + id + ", name=" + name + ", sal=" + sal + ", desig=" + desig + ", exp=" + exp + ", loc="
				+ loc + ", gender=" + gender + "]";
	}
	
	
	
}
public class TwoDAarray {
	private final static int ID=0;
	private final static int NAME=1;
	private final static int SAL=2;
	private final static int DESIG=3;
	private final static int EXP=4;
	private final static int LOC=5;
	private final static int GENDER=6;
	
	private String[][] emp=  { { "101", "Asha", "85000", "Java Full Stack Developer", "5", "Hyderabad", "Female" },
			{ "102", "Rahul", "92000", "Backend Developer", "7", "Bengaluru", "Male" },
			{ "103", "Sneha", "98000", "Java Full Stack Developer", "6", "Hyderabad", "Female" },
			{ "104", "Kiran", "76000", "Java Full Stack Developer", "4", "Hyderabad", "Male" },
			{ "105", "Divya", "88000", "QA Engineer", "8", "Chennai", "Female" },
			{ "106", "Arjun", "105000", "Technical Lead", "10", "Pune", "Male" },
			{ "107", "Priya", "91000", "Java Full Stack Developer", "9", "Hyderabad", "Female" }, };

	
public static void main(String[] args) {
	TwoDAarray t=new TwoDAarray();
	//t.maxSalary();
	t.max();
}
public void maxSalary() {
    int max = 0;

    for (int i = 1; i < emp.length; i++) {
        if (Double.parseDouble(emp[i][SAL]) >
            Double.parseDouble(emp[max][SAL])) {

            max = i;
        }
    }

    System.out.println("Employee with Maximum Salary:");

    for (int j = 0; j < emp[max].length; j++) {
        System.out.print(emp[max][j] + " ");
    }
}

public void max() {
	 Optional<String[]> op = Arrays.stream(emp)
	            .max(Comparator.comparingDouble(e -> Double.parseDouble(e[SAL])));

	    op.ifPresent(e -> System.out.println(Arrays.toString(e)));
}
}
