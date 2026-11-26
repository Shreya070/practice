package practice;

import java.util.Arrays;

public class SecondHighest {
public static void main(String[] args) {
	int arr[]= {3,6,2,67, 89, 89, 23, 45, 45, 43};
	Arrays.sort(arr);

System.out.println(arr[arr.length-3]);
}
	
//	public static int findSecondLargest(int[] arr)
//	{
//		int first =Integer.MIN_VALUE;
//		int second =Integer.MIN_VALUE;
//		if (int num>first) {
//			second= first;
//			
//			first =num;
//			
//			
//		}
//	}
}
