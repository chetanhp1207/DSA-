package stack;

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueue2 {
	Queue<Integer> q=new LinkedList<Integer>();
	
	void push(int v) {
		q.add(v);
		for(int i=0;i<q.size()-1;i++) {
			q.add(q.remove());
		}
	}
	void pop() {
		if(q.isEmpty())
			System.out.println("No elements present");
		System.out.println("the element removed is: "+q.remove());
	}
	void peek() {
		if(q.isEmpty())
			System.out.println("No elements present");
		System.out.println("Element at top is: "+q.peek());
	}
	void display() {
		if(q.isEmpty())
			System.out.println("No elements present");
		System.out.println("The elements are:");
		for (int i: q) {
			System.out.print(i+" ");
		}
		System.out.println();
	}
	void isEmpty() {
		if(q.isEmpty())
			System.out.println("Yes Empty");
		else
			System.out.println("elements present");
	}
	public static void main(String[] args) {
		StackUsingQueue2 st=new StackUsingQueue2();
		st.push(10);st.push(20);st.push(30);st.push(40);st.push(50);
		st.push(60);
		st.display();
		st.peek();
		st.pop();
		st.pop();
		st.display();
		st.peek();
		st.isEmpty();
	}
}
