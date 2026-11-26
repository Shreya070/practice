package practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StringCounter {

    public static void main(String[] args) {
        List<String> strings = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");

        Map<String, Long> stringCounts = strings.stream()
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));

        System.out.println("String counts:");
        stringCounts.forEach((key, value) -> System.out.println(key + ": " + value));
    }
}