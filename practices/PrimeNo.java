package practices;

public class PrimeNo {
	public static void main(String[] args) {
	int num =6;
	boolean flag=false;
	for(int i =2;i<=num/2;i++) {
		{
		if(num%i==0)
			flag=true;
			break;
		}
	}
	if(flag==false)
	{
		System.out.println("no is prime");
	}
	else
	{
		System.out.println("not a prime");
	}
	}
}
	
	