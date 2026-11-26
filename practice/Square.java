package practice;

import java.util.function.Function;

@FunctionalInterface
interface S{
	public int Square(int n);
}
public class Square {
public static void main(String[] args) {
//	Function<Integer, Integer> s = n -> n*n;
//	System.out.println(s.apply(4));
	
	S st = n-> n*n ;
	System.out.println(st.Square(3));
}
}
