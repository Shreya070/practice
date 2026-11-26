package javapra;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class Example {
  public static void main(String[] args) {
	String name ="Shreya Gupta";
//	String reversed = Arrays.stream(name.split(" ")).collect(Collectors.collectingAndThen(Collectors.toList(), list->{
//		Collections.reverse(list);
//		return String.join(" ", list);
//	}));
	String result = Arrays.stream(name.split(" ")).map(word-> new StringBuilder(word).reverse().toString()).collect(Collectors.joining(" "));
	System.out.println(result);
}
}
