package practice;

import java.util.Arrays;
import java.util.List;

public class SampleStream {
  public static void main(String[] args) {
	List<String> names = Arrays.asList("shreya","janvi", "aditya");
    names.stream().filter(s ->s.startsWith("a")).forEach(System.out::println);
  }
  
}
