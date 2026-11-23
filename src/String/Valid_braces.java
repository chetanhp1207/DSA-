package String;

import java.util.Stack;

public class Valid_braces {
public static void main(String[] args) {
	String s="]][[";
	System.out.println(isValidate(s));
}

public static String isValidate(String s) {
	if(s.length()%2!=0)
		return "Invalid braces";
	Stack<Character> st=new Stack<>();
	for(char x:s.toCharArray()) {
		if(x=='('||x=='['||x=='{')
			st.push(x);
		else if(st.isEmpty()) {
		return "invalid braces";
		}
		else {
			char temp=st.pop();
			if((x==')'&& temp!='(')||(x==']' && temp!='[')||(x=='}' && temp!='{'))
				return "Invalid braces";
		}
	}
	if(st.isEmpty()) {
		return "valid braces";
	}
	return "invalid braces";
}
}
