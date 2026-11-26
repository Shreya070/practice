package javapra;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamList {

	public static void main(String[] args) {
		List<String> names= Arrays.asList("shreya", "rashi", "shreya");
		 Set<String> d = names.stream().collect(Collectors.groupingBy(f->f,Collectors.counting())).entrySet().stream().filter(e->e.getValue()>1).map(Map.Entry::getKey).collect(Collectors.toSet());
		 System.out.println("duplicates :"+d );
		
				
	}
}
