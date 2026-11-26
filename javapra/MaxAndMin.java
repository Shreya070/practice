package javapra;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MaxAndMin {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89, 56, 15, 17);

		List<Integer> maxThree = numbers.stream().sorted(Comparator.reverseOrder()).limit(3)
				.collect(Collectors.toList());
		System.out.println(maxThree);

		List<Integer> minThree = numbers.stream().sorted().limit(3).collect(Collectors.toList());
		System.out.println(minThree);

		List<Integer> startsWithOne = numbers.stream().filter(n -> String.valueOf(n).startsWith("1"))
				.collect(Collectors.toList());

		System.out.println(startsWithOne);
		
		

	}

}
