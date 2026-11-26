package practice;

import java.util.*;
import java.util.stream.Collectors;

public class RotateEvenOddJava8 {
	public static void main(String[] args) {
		List<Integer> input = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
		List<Integer> result = rotateEvenOdd(input);
		System.out.println(result);
	}

	public static List<Integer> rotateEvenOdd(List<Integer> input) {
		// Separate even and odd using Java 8 streams
		List<Integer> even = input.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());

		List<Integer> odd = input.stream().filter(n -> n % 2 != 0).collect(Collectors.toList());

		// Left rotate even
		if (!even.isEmpty()) {
			even.add(even.remove(0));
		}

		// Right rotate odd
		if (!odd.isEmpty()) {
			odd.add(0, odd.remove(odd.size() - 1));
		}

		// Merge back based on original parity
		Iterator<Integer> evenItr = even.iterator();
		Iterator<Integer> oddItr = odd.iterator();

		return input.stream().map(n -> n % 2 == 0 ? evenItr.next() : oddItr.next()).collect(Collectors.toList());
	}
}
