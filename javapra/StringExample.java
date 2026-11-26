package javapra;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class StringExample {
	
		public static void main(String[] args)
		{
		String str ="hello good morning";
		Map<Character, Long> charCount = str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c, LinkedHashMap::new,Collectors.counting()));
		System.out.print("Non-repeated chars: ");
		charCount.entrySet().stream().filter(entry->entry.getValue()==1).forEach(entry->System.out.print(entry.getKey()+ ""));
    System.out.println();
		String rev =new StringBuilder(str).reverse().toString();
		System.out.println("rev Str: " +rev);
		}}

