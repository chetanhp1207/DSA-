package queue;

import java.util.Stack;

public class QueueusingStack {
	Stack<Integer> s1=new Stack<Integer>();
	Stack<Integer> s2=new Stack<Integer>();
	
	void enque(int v) {
		while(!s1.isEmpty()) {
			s2.push(s1.pop());
		}
		s1.push(v);
		while(!s2.isEmpty()) {
			s1.push(s2.pop());
		}
	}
	void peek() {
		if(s1.isEmpty()) {
			System.out.println("no elements present");
		}
		System.out.println("The element at the front is"+s1.peek());
	}
	void disp() {
		if(s1.isEmpty()) {
			System.out.println("no elements present");
		}
		System.out.println("The elements are: ");
		for(int x:s1) {
			System.out.print(x+" ");
		}
		System.out.println();
	}
	void deque() {
		if(s1.isEmpty()) {
			System.out.println("no elements present");
		}
		System.out.println("The element deleted is: "+s1.pop());
	}
	public static void main(String[] args) {
		QueueusingStack q=new QueueusingStack();
		q.enque(10);q.enque(20);q.enque(30);q.enque(40);q.enque(50);q.enque(60);
		q.disp();
		q.peek();
		q.deque();
		q.disp();
	}
}
