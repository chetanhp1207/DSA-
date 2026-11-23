
package sorting;

 class Student {

    int id;
    String name;
    char grade;

    Student(int id, String name, char grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    public String toString() {
        return id + " " + name + " " + grade;
    }
}


public class Student1 {

    Student[][] s;

    Student1(int row, int col) {
        s = new Student[row][col];
    }

    public void insert(int row, int col, Student val) {
        try {
            if (s == null) {
                System.out.println("Array is deleted");
                return;
            }

            if (s[row][col] == null) {
                s[row][col] = val;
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
        if (s == null) {
            System.out.println("Array is deleted");
            return;
        }

        for (int i = 0; i < s.length; i++) {
            for (int j = 0; j < s[i].length; j++) {
                if (s[i][j] != null) {
                    System.out.println(s[i][j]);
                }
            }
        }
    }
    public void search(int id) {
        if (s == null) {
            System.out.println("Array is deleted");
            return;
        }

        for (int i = 0; i < s.length; i++) {
            for (int j = 0; j < s[i].length; j++) {
                if (s[i][j] != null && s[i][j].getId() == id) {
                    System.out.println("Student found at row "
                            + i + " and column " + j);
                    System.out.println(s[i][j]);
                    return;
                }
            }
        }

        System.out.println("Student not found");
    }

    public void searchByIndex(int row, int col) {
        if (s == null) {
            System.out.println("Array is deleted");
            return;
        }

        try {
            if (s[row][col] != null) {
                System.out.println(s[row][col]);
            } else {
                System.out.println("Position is empty");
            }
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index");
        }
    }
    public void deleteByIndex(int row, int col) {
        if (s == null) {
            System.out.println("Array is deleted");
            return;
        }

        try {
            if (s[row][col] != null) {
                s[row][col] = null;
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
        if (s == null) {
            System.out.println("Array is deleted");
            return;
        }

        for (int i = 0; i < s.length; i++) {
            for (int j = 0; j < s[i].length; j++) {
                if (s[i][j] != null && s[i][j].getId() == id) {
                    s[i][j] = null;
                    System.out.println("Student deleted");
                    return;
                }
            }
        }

        System.out.println("Student not found");
    }
    
    public void delete() {
        s = null;
        System.out.println("Array deleted");
    }

    public static void main(String[] args) {

        Student1 s2 = new Student1(2, 3);

        s2.insert(0, 0, new Student(101, "Manoj", 'A'));
        s2.insert(0, 1, new Student(102, "Krish", 'B'));
        s2.insert(0, 2, new Student(103, "Chethan", 'C'));

        s2.insert(1, 0, new Student(104, "Raj", 'C'));
        s2.insert(1, 1, new Student(105, "Sharath", 'D'));

        System.out.println("\nTraversal:");
        s2.traversal();

        System.out.println("\nSearch:");
        s2.search(102);

        System.out.println("\nSearch by Index:");
        s2.searchByIndex(1, 0);

        System.out.println("\nDelete by ID:");
        s2.deleteById(103);

        System.out.println("\nDelete by Index:");
        s2.deleteByIndex(1, 0);

        System.out.println("\nTraversal:");
        s2.traversal();

        System.out.println("\nDelete array:");
        s2.delete();

       
    }
}
