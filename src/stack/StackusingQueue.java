package stack;

import java.util.LinkedList;
import java.util.Queue;

public class StackusingQueue {
  Queue<Integer> q1=new LinkedList<Integer>();
  Queue<Integer> q2=new LinkedList<Integer>();
  
  void push(int v) {
	  while(!q1.isEmpty()) {
		  q2.add(q1.poll());
	  }
	  q1.add(v);
	  while(!q2.isEmpty()) {
		  q1.add(q2.poll());
	  }
  }
  void peek() {
	  if(q1.isEmpty()) {
		  System.out.println("there is no elements");
	  }
	  System.out.println("the element at the top is: "+q1.peek());
  }
  void disp() {
	  if(q1.isEmpty()) {
		  System.out.println("there is no elements");
	  }
	  for(int x:q1) {
		  System.out.print(x+" ");
	  }
	  System.out.println();
  }
  void pop() {
	  if(q1.isEmpty()) {
		  System.out.println("there is no elements");
	  }
	  System.out.println("element deleted is : "+q1.poll());
  }
  public static void main(String[] args) {
	StackusingQueue st=new StackusingQueue();
	st.push(10);st.push(20);st.push(30);st.push(40);st.push(50);
	st.push(10);
	st.disp();
	st.pop();
	st.disp();
	st.peek();
}
}
