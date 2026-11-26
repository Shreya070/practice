package practice;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PrimeNum {
	
//	public static void main(String[] args) {
//		 
//		IntStream.range(200, 300).filter(PrimeNum::isPrime).forEach(System.out::println);
//	}
//	public static boolean isPrime(int n) {
//		if(n<2) return false;
//		return IntStream.rangeClosed(2, (int)Math.sqrt(n)).allMatch(i->n%i!=0);
//	}
	
	public static void main(String[] args) {
		String str ="Java Programming";
		str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c, Collectors.counting())).entrySet().stream().filter(e->e.getValue()>1).forEach(e->System.out.println(e.getKey() +" "+e.getValue()));
	}

}
