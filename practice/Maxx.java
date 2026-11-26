package practice;
import java.util.Arrays;
import java.util.List;


public class Maxx {
public static void main(String[] args) {
	List<Integer> numbers = Arrays.asList(1,2,3,4);
    int max = numbers.stream()
            .max(Integer::compare)
            .get();
             System.out.println(max); // Output: 5
}
	
}

