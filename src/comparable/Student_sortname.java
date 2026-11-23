package comparable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Student_sortname {
	String sname;
    int age;
    int marks;
    double cgpa;
	public Student_sortname(String sname, int age, int marks, double cgpa) {
		this.sname = sname;
		this.age = age;
		this.marks = marks;
		this.cgpa = cgpa;
	}
	public String toString() {
		return sname + " " + age + " " + marks + " " + cgpa;

	}
	public static void main(String[] args) {
		Student_sortname s1=new Student_sortname("ram", 21, 478, 7.2);
		Student_sortname s2=new Student_sortname("chandru", 21, 568, 9.2);
		Student_sortname s3=new Student_sortname("omkar", 21, 618, 9.5);
		Student_sortname s4=new Student_sortname("sunil", 21, 569, 9.2);

		List<Student_sortname> l1=new ArrayList<Student_sortname>(Arrays.asList(s1,s2,s3,s4));
		
		Comparator<Student_sortname> com=(Student_sortname a,Student_sortname b)->a.sname.compareTo(b.sname);
		Collections.sort(l1,com.reversed());
		
		l1.forEach(System.out::println);
		
		
		}
	}



