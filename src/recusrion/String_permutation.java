package recusrion;

public class String_permutation {
public static void main(String[] args) {
	String s="dog";
	permute(s,"");
}
static void permute(String s,String res) {
	if(s.isEmpty()) {
		System.out.println(res);
		return;
	}
	for (int i = 0; i < s.length(); i++) {
		char ch=s.charAt(i);
		String remain=s.substring(0,i)+s.substring(i+1);
		permute(remain,res+ch);
	}
}
}
