package practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Sq {
	public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3);
        List<Integer> squares = numbers.stream()
                                        .map(n -> n * n)
                                        .collect(Collectors.toList());
        System.out.println(squares); // Output: [1, 4, 9]
    }
}
