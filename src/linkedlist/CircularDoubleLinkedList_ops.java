
package linkedlist;

class Node3 {
    Node3 next, prev;
    int data;
}

class CDLL {

    Node3 head, tail;
    int size;

    void create(int v) {
        Node3 n = new Node3();
        n.data = v;

        head = tail = n;
        n.prev = n.next = n;
        size = 1;
    }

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

        Node3 n = new Node3();
        n.data = v;

        if (loc == 0) {
            n.next = head;
            n.prev = tail;

            head.prev = n;
            tail.next = n;
            head = n;
        }
        else if (loc >= size) {
            n.next = head;
            n.prev = tail;

            tail.next = n;
            head.prev = n;
            tail = n;
        }
        else {
            Node3 temp = head;

            for (int i = 0; i < loc - 1; i++) {
                temp = temp.next;
            }

            n.next = temp.next;
            n.prev = temp;

            temp.next.prev = n;
            temp.next = n;
        }

        size++;
    }

    void traversal() {

        if (head == null) {
            System.out.println("There are no elements");
            return;
        }

        Node3 t = head;

        do {
            System.out.print(t.data + " ");
            t = t.next;
        } while (t != head);

        System.out.println();
    }

    void search(int v) {

        if (head == null) {
            System.out.println("There are no elements");
            return;
        }

        Node3 t = head;
        int i = 0;

        do {
            if (t.data == v) {
                System.out.println("Element present at loc: " + i);
                return;
            }

            t = t.next;
            i++;

        } while (t != head);

        System.out.println("Element not found");
    }

    void delete(int loc) {

        if (head == null) {
            System.out.println("There are no elements");
            return;
        }

        if (loc < 0 || loc >= size) {
            System.out.println("Invalid location");
            return;
        }

        if (head == tail) {
            head = tail = null;
            size = 0;
            return;
        }

        if (loc == 0) {
            head = head.next;
            head.prev = tail;
            tail.next = head;
            size--;
            return;
        }

        if (loc == size - 1) {
            tail = tail.prev;
            tail.next = head;
            head.prev = tail;
            size--;
            return;
        }

        Node3 temp = head;

        for (int i = 0; i < loc; i++) {
            temp = temp.next;
        }

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;

        size--;
    }
    
    
}

public class CircularDoubleLinkedList_ops {

    public static void main(String[] args) {

        CDLL cd = new CDLL();

        cd.create(10);

        cd.insert(1, 20);
        cd.insert(3, 30);
        cd.insert(2, 15);
        cd.insert(4, 40);

        System.out.println("Circular Doubly Linked List:");
        cd.traversal();
        cd.search(30);
        cd.delete(4);
        cd.delete(2);

        System.out.println("After deletion:");
        cd.traversal();

        System.out.println("Size: " + cd.size);
    }
}
