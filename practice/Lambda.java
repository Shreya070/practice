package practice;

import java.util.function.Function;

@FunctionalInterface
interface interf {
	public void add(int a, int b);
}

public class Lambda {
	public static void main(String[] args) {
		interf i = (a, b) -> System.out.println(a + b);
		i.add(3, 4);
	}
}
