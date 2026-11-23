package String;

public class Anagram_length {
public static void main(String[] args) {
	String s="aabb";
	int i=0,j=s.length()-1;
	int count=0;
	while(i<j) {
		if(s.charAt(i)==s.charAt(j))
		count+=1;
		else
			count+=2;
		i++;
		j--;
	}
	System.out.println(count);
}
}


//int i=0,j=s.length()-1;
//int count=0;
//while(i<j) {
//	if(s.charAt(i)==s.charAt(j))
//	count+=1;
//	else
//		count+=2;
//	i++;
//	j--;
//}