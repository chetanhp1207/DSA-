package String;

public class Valid_IPv4 {
public static void main(String[] args) {
	String s="192.66.54.23";
	System.out.println(isvalid(s));
	
}
public static boolean isvalid(String s) {
	String st[]=s.split("\\.");
	if(st.length!=4)
		return false;
	for(String part:st) {
		if(part.length()==0||part.length()>3)
			return false;
		if(part.length()>1 && part.charAt(0)=='0')
			return false;
		for(int i=0;i<part.length();i++) {
			if(!Character.isDigit(part.charAt(i)))
				return false;
		}
		int num=Integer.parseInt(part);
		if(num<0||num>255)
			return false;
	}
	return true;
}
}
