package comparable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Student {

    String sname;
    int age;
    int marks;
    double cgpa;
    public Student(String sname, int age, int marks, double cgpa) {
        this.sname = sname;
        this.age = age;
        this.marks = marks;
        this.cgpa = cgpa;
    }
    public String toString() {
        return sname + " " + age + " " + marks + " " + cgpa;
    }
    public static void main(String[] args) {

        Student s1 = new Student("Ram", 22, 578, 9.2);
        Student s2 = new Student("Sham", 22, 594, 9.6);
        Student s3=new Student("Raju",23,451,8.45);
        Student s4= new Student("Tom", 22, 485, 8.7);

        List<Student> l1 = new ArrayList<>(Arrays.asList(s1, s2, s3,s4));

        Comparator<Student> com =(Student a, Student b) -> (a.marks > b.marks) ? 1 : -1;

        Collections.sort(l1, com.reversed());

        l1.forEach(obj -> System.out.println(obj));
    }
}