package comparable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Student_sortcgpa {
	  String sname;
	    int age;
	    int marks;
	    double cgpa;
		public Student_sortcgpa(String sname, int age, int marks, double cgpa) {
			
			this.sname = sname;
			this.age = age;
			this.marks = marks;
			this.cgpa = cgpa;
		}
		
		public String toString() {
			return sname + " " + age + " " + marks + " " + cgpa;
		}
	    public static void main(String[] args) {
	    	Student_sortcgpa s1=new Student_sortcgpa("ram", 21, 478, 7.2);
			Student_sortcgpa s2=new Student_sortcgpa("chandru", 21, 568, 9.2);
			Student_sortcgpa s3=new Student_sortcgpa("omkar", 21, 618, 9.5);
			Student_sortcgpa s4=new Student_sortcgpa("sunil", 21, 569, 9.2);

			List<Student_sortcgpa> l1=new ArrayList<Student_sortcgpa>(Arrays.asList(s1,s2,s3,s4));
			
			Comparator<Student_sortcgpa> com=(Student_sortcgpa a,Student_sortcgpa b)->a.cgpa > b.cgpa ? 1: -1;
			Collections.sort(l1,com.reversed());
			
			l1.forEach(System.out::println );
		}
}
