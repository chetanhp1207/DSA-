package comparable;
//writing lambda expression for interface with wit no parameter
interface A{
	void greet();
}
//lamda expression with single parameter
interface Area{
	void area(int r);
}
//lamda expression with multiple parameter
interface Add{
	void add(int a,int b,int c);
}
//lamda function with multiple statements
interface cal{
	void calculate(int n);
}
//lamda functions with return value
interface Multiply{
	int mul(int a,int b);
}
public class Lamda {
	public static void main(String[] args) {
		System.out.println("\n\n lamda expression with no parameter");
		A a=()->System.out.println("hello java");
		a.greet();
		Area a1= b->{
			System.out.println("\n\nlamda expression with one parameter");
			double ar=3.142*b*b;
			System.out.println("area of cirecle of radius"+b+"= "+ar);
		};
		a1.area(5);
		System.out.println("\n\nlamda expression with multiple parameter");
		Add ad=( x, y,z ) ->System.out.println(x+y+z);
		ad.add(2, 3, 6);
		System.out.println("\n\nlamda expression with multiple statements");
		cal cl=m->{
			int sq=m*m;
			int cu=m*m*m;
			System.out.println("square of number is:"+sq);
			System.out.println("cube of number is"+cu);
		};
		cl.calculate(6);
		System.out.println("\n\n lamda function with return type");
		Multiply m1=(e,f)->{
			System.out.println("Find product of "+e+" "+ f);
			return e*f;
		};
		System.out.println("the product is: "+m1.mul(2, 8));
			
		System.out.println("\n\nvariable capture in lamda expression");
		int var1=45;
		Runnable r=()->System.out.println("the value is: "+var1);
		r.run();
		
	}
}
