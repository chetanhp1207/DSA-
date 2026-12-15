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
	
	//search
	void search(int v) {
		Node2 temp=head;
		int loc=0;
		while(temp!=null) {
			if(temp.data==v) {
				System.out.println("Value  found at:"+loc);
				return;
			}
			temp=temp.next;
			loc++;
			
		}
		System.out.println("value not found");
	}
	
	void reverse() {
		if(tail==null) {
			System.out.println("there are no values");
		}
		Node2 temp=tail;
		System.out.println("tail-><-");
		while(temp!=null) {
			System.out.print(temp.data+"-><- ");
			temp=temp.prev;
		}
		System.out.println("head");
	}
	void delete(int loc) {
		if(head==tail) {
			System.out.println("no values in list");
			return;
		}
		if(loc<0 || loc>=size) {
			System.out.println("invalid location");
			return;
		}
		
		if(loc==0) {
			head=head.next;
			head.prev=null;
			size--;
			return;
			
		}
		if(loc==size-1) {
			tail=tail.prev;
			tail.next=null;
			size--;
			return;
		}
		//delete at specific location
		Node2 temp=head;
		for (int i = 0; i < loc; i++) {
			temp=temp.next;
		}
		temp.prev.next=temp.next;
		temp.next.prev=temp.prev;
		size--;
	}
}
public class DoublyLinkedList_ops {
	public static void main(String[] args) {
		DLL dl=new DLL();
		dl.create(10);
		dl.traversal();
		dl.insert(0, 5);
		dl.insert(1, 30);
		dl.insert(2, 15);
		dl.traversal();
		dl.insert(3, 20);
		dl.insert(4, 25);
		dl.insert(0, 18);
		dl.traversal();
		dl.reverse();
		dl.search(15);
		dl.delete(0);
		dl.delete(5);
		dl.delete(2);
		dl.traversal();
		
	}
}
