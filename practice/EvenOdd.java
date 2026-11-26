package practice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EvenOdd {
public static void main(String[] args) {
	List<Integer> I = Arrays.asList(1,2,3,4);
//	List<Integer> even=	I.stream().filter(n->n%2==0).collect(Collectors.toList());
//	System.out.println(even);
	
	Map<Integer, Integer> eo = I.stream().collect(Collectors.toMap( n->n,n->n%2));
	System.out.println(eo);
}
}
