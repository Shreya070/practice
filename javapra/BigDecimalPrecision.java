package javapra;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class BigDecimalPrecision {
//    public static void main(String[] args) {
//        List<BigDecimal> numbers = Arrays.asList(
//            new BigDecimal("1.23456"),
//            new BigDecimal("2.34567"),
//            new BigDecimal("3.45678")
//        );
//
//        List<BigDecimal> rounded = numbers.stream()
//            .map(num -> num.setScale(3, BigDecimal.ROUND_HALF_UP))
//            .collect(Collectors.toList());
//
//        rounded.forEach(System.out::println);
//    }
	


	
	    public static void main(String[] args) {
	        List<Double> numbers = Arrays.asList(1.23456, 2.34567, 3.45678);

	        DecimalFormat df = new DecimalFormat("#.###");

	        List<Double> formatted = numbers.stream()
	            .map(num -> Double.valueOf(df.format(num)))
	            .collect(Collectors.toList());

	        formatted.forEach(System.out::println);
	    }
	}
