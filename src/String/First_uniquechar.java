package String;
//leetcode 387
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class First_uniquechar {
public static void main(String[] args) {
	String s="abcdd";
	System.out.println(first(s));
}
public static int first(String s) {

    LinkedHashMap<Character, Integer> hm = new LinkedHashMap<>();

   for (int i = 0; i < s.length(); i++) {
      char ch = s.charAt(i);

        hm.put(ch, hm.getOrDefault(ch, 0) + 1);
    }

    for (Entry<Character, Integer> entry : hm.entrySet()) {

        if (entry.getValue() == 1) {
           return s.indexOf(entry.getKey());
}  
   }
   return -1;
		
}
}