package practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Sreama {
	public static void main(String[] args) {
		List<String> a = Arrays.asList("shreya", "rashi");
		List<String> ab	= a.stream().filter(s->s.startsWith("s") && s.endsWith("a")).collect(Collectors.toList());
		System.out.println(ab);
	
	}
	
}
