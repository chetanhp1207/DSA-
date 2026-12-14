package linkedlist;
class Node2{
	int data;
	Node2 prev,next;
}
class DLL{
	Node2 head,tail;
	int size;
	//create
	void create(int v) {
		if(head==null) {
			Node2 n=new Node2();
			n.data=v;
			n.prev=n.next=null;
			head=tail=n;
			size=1;
		}
	}
	void insert(int loc,int v) {
		if(head==null) {
			create(v);
		}
		Node2 n=new Node2();
		n.data=v;
		if(loc==0) {
			n.next=head;
			n.prev=null;
			head.prev=head=n;
		}
		else if(loc>=size) {
			n.next=null;
			n.prev=tail;
			tail=tail.next=n;
		}
		else {
			Node2 temp=head;
			for (int i = 0; i < loc-1; i++) {
				temp=temp.next;
			}
			n.next=temp.next;
			n.prev=temp;
			temp.next=n;
			n.next.prev=n;
		}
		size++;
	}
	void traversal() {
		Node2 temp=head;
		System.out.println("head--> ");
		while(temp!=null) {
			System.out.print("<--"+temp.data+" -->");
			temp=temp.next;
		}
		System.out.println("<--tail");
	}
}
public class DoublyLinkedList_ops {
	public static void main(String[] args) {
		DLL dl=new DLL();
		dl.create(10);
		dl.traversal();
		dl.insert(0, 5);
		dl.insert(2, 15);
		dl.traversal();
		
	}
}
