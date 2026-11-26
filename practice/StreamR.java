package practice;

import java.util.Map;
import java.util.stream.Collectors;

public class StreamR {
	
	
	public static void main(String[] args) {
		String st = "shreeeyaa";
		Map<Character, Long> ch = st.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,Collectors.counting()));
		ch.entrySet().stream().filter(e->e.getValue()>1).forEach(e->System.out.println(e.getKey()+" "+ e.getValue()));
	}

}
