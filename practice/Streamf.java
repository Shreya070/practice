package practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Streamf {
public static void main(String[] args) {
	List<String>st= Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Stapler", "Note Book", "Pencil", "Pencil");
	Map<String, Long> f = st.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
	System.out.println(f);
}
}
