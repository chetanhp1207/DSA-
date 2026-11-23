package String;

//import java.util.Stack;


interface A {
	int add();
}
interface B {
	int add();
}

class C implements A,B{

	@Override
	public int add() {
		// TODO Auto-generated method stub
		return 0;
	}
	
}

public class String_practice {
public static void main(String[] args) {
	
//	C a = new C();
//	System.out.println(a.add());
	
	A a1=new C();
	System.out.println(a1.add());
	
	C c1=(C) a1;
	System.out.println(c1.add());
//	String s1=new String("hii");
////	String s2=new String("hi");
//	System.out.println(s1);
//	System.out.println(s2);
//	System.out.println(s1==s2);
//	System.out.println(s1.equals(s2));
	
	//String s1="hi";
//	String s2="hi";
//	s2=s2+"i";
//	System.out.println(s1==s2);
//	System.out.println(s1.equals(s2));
	
//	Stack s=new Stack();
//	s.add(1);
//	System.out.println(s);
//	s.add(2);
//	System.out.println(s);
	
//	PriorityQueue<Integer> pq=new PriorityQueue<Integer>();
//	pq.add(4);
//	System.out.println(pq);
	
	
	
}
}
