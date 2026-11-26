package practice;

public class Fibbo {
	
	static void fib(int N)
	{
		int n1=0;
		int n2=1;
		
		
		for(int x=0;x<N;x++)
		{
			System.out.println(n1+ " ");
			int n3 =n1+n2;
			n1=n2;
			n2=n3;
		}
		

	}
public static void main(String[] args) {
	fib(8);
		
}
}
