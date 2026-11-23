package String;

import java.util.HashSet;
import java.util.Set;

public class Longest_substring_wo {
    public static void main(String[] args) {
        String s = "abbcaadbb";
        Set<Character> st = new HashSet<>();

        int j = 0, max = 0, start = 0;

        for (int i = 0; i < s.length(); i++) {
            while (st.contains(s.charAt(i))) {
                st.remove(s.charAt(j));
                j++;
            }

            st.add(s.charAt(i));

            if (i - j + 1 > max) {
                max = i - j + 1;
                start = j;
            }
        }

        System.out.println(max + " " + s.substring(start, start + max));
    }
}