
package linkedlist;

class Tode {

    int data;
    Tode next;

}

class CSLL {

    Tode head, tail;
    int size;

    void create(int v) {

        Tode n = new Tode();
        n.data = v;

        n.next = n;
        head = tail = n;

        size = 1;
    }

    // Insertion
    void insert(int loc, int v) {

        if (loc < 0) {
            System.out.println("Invalid location");
            return;
        }

        if (head == null) {

            if (loc == 0) {
                create(v);
            } else {
                System.out.println("Invalid location");
            }

            return;
        }

        Tode n = new Tode();
        n.data = v;

        // Insertion at first
        if (loc == 0) {

            n.next = head;
            head = n;
            tail.next = head;
        }

        // Insertion at last
        else if (loc >= size) {

            n.next = head;
            tail.next = n;
            tail = n;
        }

        // Insertion at middle
        else {

            Tode temp = head;

            for (int i = 0; i < loc - 1; i++) {
                temp = temp.next;
            }

            n.next = temp.next;
            temp.next = n;
        }

        size++;
    }

    // Traversal
    void traverse() {

        if (head == null) {
            System.out.println("There are no elements");
            return;
        }

        Tode t = head;

        do {
            System.out.print(t.data + " -> ");
            t = t.next;
        } while (t != head);

        System.out.println("head");
    }

    // Search by value
    void search(int v) {

        if (head == null) {
            System.out.println("There is no value");
            return;
        }

        Tode t = head;
        int i = 0;

        do {

            if (t.data == v) {
                System.out.println("The value present in " + i + " loc");
                return;
            }

            t = t.next;
            i++;

        } while (t != head);

        System.out.println("The value not found");
    }

    // Delete operation
    void delete(int loc) {

        if (head == null) {
            System.out.println("There are no elements");
            return;
        }

        if (loc < 0 || loc >= size) {
            System.out.println("Invalid location");
            return;
        }

        // Delete only node
        if (head == tail) {
            head = tail = null;
            size = 0;
            return;
        }

        // Delete first
        if (loc == 0) {

            head = head.next;
            tail.next = head;

            size--;
            return;
        }

        // Delete last
        if (loc == size - 1) {

            Tode temp = head;

            for (int i = 0; i < size - 2; i++) {
                temp = temp.next;
            }

            tail = temp;
            tail.next = head;

            size--;
            return;
        }

        // Delete middle
        Tode temp = head;

        for (int i = 0; i < loc - 1; i++) {
            temp = temp.next;
        }

        temp.next = temp.next.next;

        size--;
    }

}

public class CircularLinkedList_ops {

    public static void main(String[] args) {

        CSLL s = new CSLL();

        s.create(10);
        s.insert(1, 20);
        s.insert(0, 9);
        s.insert(3, 40);
        s.insert(2, 30);

        System.out.println("Circular Singly Linked List:");
        s.traverse();

        s.search(30);

        s.delete(4);
        s.delete(2);

        System.out.println("After deletion:");
        s.traverse();

        System.out.println("Size: " + s.size);
    }

}
