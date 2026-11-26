package practice;

import java.util.Arrays;
import java.util.List;


import java.util.stream.Collectors;
 
public class Sample1Stream {
	public static void main(String[] args) {
		List<String> Strings = Arrays.asList("USA", "Japan", "France", "Germany", "Italy", "U.K.", "Canada");
 
		String resultString = Strings.stream().map(String::toUpperCase).collect(Collectors.joining(" "));
 
		System.out.println(resultString);
	}
 
}