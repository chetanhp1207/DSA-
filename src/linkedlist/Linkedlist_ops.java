
package linkedlist;

class Node {
    int data;
    Node next;
}

class SLL {

    Node head;
    Node tail;
    int size;

    // Create first node
    void create(int v) {
        Node n = new Node();
        n.data = v;
        n.next = null;

        head = tail = n;
        size = 1;
    }

    // Insert node at given location
    void insert(int loc, int val) {

        if(head == null) {
            create(val);
            return;
        }

        Node n = new Node();
        n.data = val;
        n.next = null;

        // Insertion at first
        if(loc == 0) {
            n.next = head;
            head = n;
        }

        // Insertion at last
        else if(loc >= size) {
            tail.next = n;
            tail = n;
        }

        // Insertion at middle
        else {
            Node temp = head;

            for(int i = 0; i < loc - 1; i++) {
                temp = temp.next;
            }

            n.next = temp.next;
            temp.next = n;
        }

        size++;
    }

    // Traversal
    void traversal() {
        Node t = head;

        System.out.print("head --> ");

        while(t != null) {
            System.out.print(t.data + " ");
            t = t.next;
        }

        System.out.println("--> tail");
    }
    
    void delete(int loc) {
    	if(head==null) {
    		System.out.println("No value present");
    		return;
    	}
    	
    	 if (loc < 0 || loc >= size) {
    	        System.out.println("Invalid location");
    	        return;
    	    }

    	if(head==tail) {
    		head=tail=null;
    		size=0;
    		return;
    	}
    	//delete at first
    	if(loc==0) {
    		head=head.next;
    		size--;
    		return;
    	}
    	//delete at last
    	if(loc==size-1) {
    		Node temp=head;
    		while(temp.next!=tail) {
    			temp=temp.next;
    		}
    		temp.next=null;
    		tail=temp;
    		size--;
    		return;
    	}
    	//delete at middle
    	Node t=head;
    	for (int i = 0; i < loc-1; i++) {
			t=t.next;
		}
    	t.next=t.next.next;
    	size--;
    	
    }
    public void size() {
    	System.out.println(size);
    }
    public void middle() {
    	Node slow=head;
    	Node fast=head;
    	while(fast!=null && fast.next!=null) {
    		slow=slow.next;
    		fast=fast.next.next;
    	}
    	System.out.println(slow.data);
    }
    public void reverse() {
    	Node prev=null,next=null,curr=head;
    	while(curr!=null) {
    		next=curr.next;
    		curr.next=prev;
    		prev=curr;
    		curr=next;
    	}
    	head=prev;
    }

}

public class Linkedlist_ops {

    public static void main(String[] args) {

        SLL sl = new SLL();

        sl.create(10);

        //sl.insert(0, 20);
        sl.insert(1, 30);
        sl.insert(2, 40);
        sl.insert(1, 50);
        sl.insert(3, 70);
        sl.insert(5, 90);
        sl.traversal();
        sl.delete(0);
        sl.size();
        //sl.delete(2);
        sl.delete(3);
        sl.traversal();
        sl.middle();
        sl.reverse();
        sl.traversal();
        System.out.println("Size: " + sl.size);
    }
}
