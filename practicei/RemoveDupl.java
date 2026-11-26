package practicei;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDupl {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1,2,3,4,23,4,5,2,1);
		List<Integer> lista=list.stream().distinct().collect(Collectors.toList());
		System.out.println(lista);
	}

}
