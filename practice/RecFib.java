package practice;

public class RecFib {
public static void main(String[] args) {
	fib(10);
	
}

public static void fib(int n)
{
	int n1 =0;
	int n2 =1;
	int n3;
	if(n<0)
		System.out.println("not valid");
	else {
		for(int i =1; i<=n;i++)
		{
			
		System.out.println(n1 + " ");
		n3 =n1+n2;
		n1 =n2;
		n2=n3;
		
	}
	}
}
}
