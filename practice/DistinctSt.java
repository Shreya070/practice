package practice;

import java.util.stream.Collectors;

public class DistinctSt {

	public static void main(String[] args) {
		String s = "wweellccoommee";
		String st = s.chars().distinct().mapToObj(c->String.valueOf((char )c)).collect(Collectors.joining());
		System.out.println(st);
		
	}

}
