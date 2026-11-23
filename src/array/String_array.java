package array;

public class String_array {
String[] s;
public void create(int size) {
	s=new String[size];
}
public void insert(int i,String val) {
	try {
		if(s[i]==null) {
			s[i]=val;
			System.out.println("value inserted");
		}
		else
			System.out.println("value already found");
	}
	catch (ArrayIndexOutOfBoundsException e) {
		System.out.println("Invalid index");
	}
}
public void traversal() {
	for (int i = 0; i < s.length; i++) {
		if(s[i]!=null)
			System.out.println(s[i]);
	}
}
public void search(String val) { 
    for (int i = 0; i < s.length; i++) { 
        if (s[i] != null && s[i].equals(val)) {
            System.out.println("value found at index : " + i); 
            return;
        } 
      
    } 
    System.out.println("value not found"); 
}

public void seachByIndex(int i) {
	try {
		if(s[i]!=null) {
			System.out.println("value found: "+s[i]);
		}
		else
			System.out.println("no value found at index "+i);
	}
	catch (ArrayIndexOutOfBoundsException e) {
		System.out.println("invalid index");
	}
	
}
public void deleteValue(String val) {
	for (int i = 0; i < s.length; i++) {
		if(s[i]!=null && s[i].equals(val)) {
			s[i]=null;
			System.out.println("value deleted");
			return;
		}
		else
			System.out.println("value not found");
	}
	
}
public void deleteByIndex(int i) {
	try {
		if(s[i]!=null) {
			s[i]=null;
			System.out.println("value deleted");
			return;
		}
		else
			System.out.println("no value found");
	}
	catch (ArrayIndexOutOfBoundsException e) {
		System.out.println("invalid index");
	}
}

public void delete() {
	s=null;
	System.out.println("String array deleted");
}

public static void main(String[] args) {
	String_array s1=new String_array();
	s1.create(6);
	s1.insert(0, "hi");
	s1.insert(1, "hello");
	s1.insert(2, "byee");
	s1.insert(3, "morning");
	s1.insert(4, "good");
	s1.traversal();
	s1.deleteByIndex(3);
	s1.deleteValue("good");
	s1.traversal();
	s1.seachByIndex(2);
	s1.search("hello");
	s1.delete();
}












}
