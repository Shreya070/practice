package practices;

public class palindrome {

	public static void main(String []args) {
		int num = 121, rev = 0;
		int temp =num;
		while (num != 0) {
			int digit = num % 10;
			rev = rev * 10 + digit; 
			num = num / 10;
		}
		System.out.println(rev);
		if(temp==rev)
		{
			System.out.println("no is palindrome");
		}
		else {
			System.out.println("no is not palindrome");
		}
		
	}
}
