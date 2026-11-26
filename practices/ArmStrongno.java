package practices;

public class ArmStrongno {

	public static void main(String []args) {
	int sumOfCubes=0, a,temp;
	int num=153;
	temp=num;
	while(num>0)
	{
		a=num%10;
		num=num/10;
		sumOfCubes=sumOfCubes+(a*a*a);
	}
	if(temp==sumOfCubes)
		System.out.println("no. is arms");
	else {
		System.out.println("not a arm");
	}
	
	
}
}