package array;

public class Array {

    int[] a;

    public void create(int size) {
        a = new int[size];

        for (int i = 0; i < size; i++) {
            a[i] = Integer.MIN_VALUE;
        }
    }

    public void insert(int i, int val) {
        try {
            if (a[i] == Integer.MIN_VALUE) {
                a[i] = val;
                System.out.println("value inserted at position " + i);
            } else {
                System.out.println("value already exists");
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("invalid index");
        }
    }

    public void traversal() {
        for (int i = 0; i < a.length; i++) {
            if (a[i] != Integer.MIN_VALUE)
                System.out.println(a[i]);
        }
    }

    public void search(int val) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == val) {
                System.out.println("element found at index " + i);
                return;
            }
        }
        System.out.println("element not found");
    }

    public void searchByIndex(int i) {
        try {
            if (a[i] != Integer.MIN_VALUE)
                System.out.println(a[i]);
            else
                System.out.println("Element not found");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid Index");
        }
    }

    public void deleteValue(int val) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == val) {
                a[i] = Integer.MIN_VALUE;
                System.out.println("value deleted");
                return;
            }
        }
        System.out.println("value not found");
    }

    public void deleteByIndex(int i) {
        try {
            if (a[i] != Integer.MIN_VALUE) {
                a[i] = Integer.MIN_VALUE;
                System.out.println("value deleted");
            } else {
                System.out.println("value not found");
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index");
        }
    }
    public void delete() {
    	a=null;
    	System.out.println("array deleted");
    }

    public static void main(String[] args) {
        Array a = new Array();

        a.create(5);

        a.insert(0, 10);
        a.insert(1, 20);
        a.insert(2, 30);
        a.insert(3, 40);
        a.insert(4, 50);

        a.traversal();

        a.search(20);

        a.searchByIndex(4);

        a.deleteValue(10);

        a.searchByIndex(3);

        a.traversal();
        a.delete();
    }
}