package practice;

import java.util.Arrays;
import java.util.List;

public class Count {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "pear", "apple");
		System.out.println(words.size());
		words.stream().sorted().forEach(s-> System.out.println(s));

		words.forEach(word -> System.out.println(word.length()));
//        long count = words.stream().count();
//        System.out.println(count); // Output: 3
		String tg = "apple";
		int count = 0;
		for (String x : words) {
			if (x.equals(tg))
				count++;
		}
		System.out.println(count + "");
	}

}
