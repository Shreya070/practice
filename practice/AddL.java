package practice;

import java.util.function.BiFunction;

public class AddL {							
public static void main(String[] args) {
	BiFunction<Integer,Integer,Integer> ab = (a,b) -> a+b;
	System.out.println(ab.apply(4, 5));
		
}
}
