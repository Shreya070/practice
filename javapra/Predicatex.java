package javapra;

import java.util.Random;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Predicatex {

	public static void main(String[] args) {
		Predicate<Integer> isEven = n -> n % 2 == 0;

		System.out.println(isEven.test(10));
		System.out.println(isEven.test(15));

		Supplier<Integer> randomNumber = () -> new Random().nextInt(100);

		System.out.println(randomNumber.get());
		System.out.println(randomNumber.get());
	}

}
