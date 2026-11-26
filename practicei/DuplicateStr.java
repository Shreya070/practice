package practicei;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateStr {
	public static void main(String[] args) {
		String str ="programming";
//		Map<String,Long> map = Arrays.stream(str.split("")).
//		collect(Collectors.groupingBy(Function.identity(),
//		Collectors.counting()));
//		map.entrySet().stream().filter(n->n.getValue()>1).forEach(System.out::println);
		
		 Arrays.stream(str.split("")).collect
		 (Collectors.groupingBy(Function.identity(),Collectors.counting()))
.forEach((k,v)-> System.out.println(k+"="+v));
		
	}

}
