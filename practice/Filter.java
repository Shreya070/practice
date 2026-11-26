package practice;

import java.util.Arrays;
import java.util.List;

public class Filter {
public static void main(String[] args) {
	List<Integer> l = Arrays.asList(1,2,3,4,6);
//	l.stream().filter(n->n%2 ==0).forEach(System.out::println);
	l.stream().filter(n->n%2 ==0).forEach(s->System.out.println(s));
}
}
