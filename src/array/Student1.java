package array;


public class Student1 {

    Student[] s;

    Student1(int size) {
        s = new Student[size];
    }

   
    public void insert(int index, Student val) {
        try {
            if (s[index] == null) {
                s[index] = val;
                System.out.println("Value inserted");
            } else {
                System.out.println("Position already occupied");
            }
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index");  
        }
    }

    public void traversal() {
        for (int i = 0; i < s.length; i++) {
            if (s[i] != null) {
                System.out.println(s[i]);
            }
        }
    }

    public void search(int id) {
        for (int i = 0; i < s.length; i++) {
            if (s[i] != null && s[i].getId()== id) {
                System.out.println("Student found at " + i + " position");
                System.out.println(s[i]);
                return;
            }
        }
        System.out.println("Student not found");
    }

    public void searchByIndex(int index) {
        try {
            if (s[index] != null) {
                System.out.println(s[index]);
            } else {
                System.out.println("Position is empty");
            }
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index");
        }
    }

    public void deleteByIndex(int index) {
        try {
            if (s[index] != null) {
                s[index] = null;
                System.out.println("Student deleted");
            } else {
                System.out.println("Position is empty");
            }
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index");
        }
    }

    public void deleteById(int id) {
        for (int i = 0; i < s.length; i++) {
            if (s[i] != null && s[i].getId() == id) {
                s[i] = null;
                System.out.println("Student deleted");
                return;
            }
        }
        System.out.println("Student not found");
    }

    public void delete() {
        s = null;
        System.out.println("Array deleted");
    }

    public static void main(String[] args) {
        Student1 s2 = new Student1(5);
        s2.insert(0, new Student(101, "Manoj", 'A'));
        s2.insert(1, new Student(102, "Krish", 'B'));
        s2.insert(2, new Student(103, "Chethan", 'C'));
        s2.insert(3, new Student(104, "Raj", 'C'));
        s2.insert(4, new Student(105,"sharath",'D'));
        s2.traversal();
        s2.search(102);
        s2.searchByIndex(2);
        s2.deleteById(103);
        s2.deleteByIndex(3);
        s2.traversal();
        s2.delete();
    }
}
