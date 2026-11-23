package stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Streamcreation {
public static void main(String[] args) {
	List<Integer> l1=new ArrayList<Integer>(Arrays.asList(1,22,34,54,21,55));
	Stream<Integer> s1=l1.stream().filter(n->n>20);
	s1.forEach(System.out::println);
	
}}