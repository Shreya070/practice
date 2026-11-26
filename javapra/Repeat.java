package javapra;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Repeat {
	 public static void main(String[] args) {
	        List<String> words = Arrays.asList("apple", "banana", "kiwi", "grapefruit");

	        words.forEach(word -> {
	            Set<Character> repeats = word.chars()
	                .mapToObj(c -> (char) c)
	                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
	                .entrySet().stream()
	                .filter(e -> e.getValue() > 1)
	                .map(Map.Entry::getKey)
	                .collect(Collectors.toSet());

	            System.out.println(word + " -> " + repeats);
	        });
	    }

}
