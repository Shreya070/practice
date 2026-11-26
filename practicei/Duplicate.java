package practicei;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Duplicate {
	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 2, 4, 2, 1, 6, 3};
		Arrays.sort(arr);
		for(int i=0;i<arr.length-1;i++)
			if(arr[i]==arr[i+1])
			{
				System.out.println(arr[i]+ "");
			}	
//		Set<Integer> seen = new HashSet<>();
//		Set<Integer> dup = new HashSet<>();		
//		for(int n:arr)
//		{
//			if(!seen.add(n))dup.add(n);
//		}
//		System.out.println("dup"+dup);
		
	}

}
