package practicei;

import java.util.Arrays;
import java.util.Comparator;

public class SecondHighest {
    public static void main(String[] args) {

        int[] arr = {7,4,9,2,1,8};

        Integer second =
                Arrays.stream(arr)
                        .boxed()
                        .sorted(Comparator.reverseOrder())
                        .skip(1)
                        .findFirst()
                        .get();

        System.out.println(second);
    }
}