package practice;

public class MaxE {
public static void main(String[] args) {
	System.out.println(findMax());
}
public static int findMax()
{
	int arr[] =new int[] {1,2,3,4,2};
	int max = arr[0];
	for(int i=1;i<arr.length;i++)
	{
		if(arr[i]> max)
			max = arr[i];
		
	}
	return max;
}
}
