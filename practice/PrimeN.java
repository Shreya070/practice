package practice;

public class PrimeN {
	
		public static void main(String[] args) {
			System.out.println(isPrime(5));
			System.out.println(isPrime(-2))	;
		}
	
		
		 static boolean isPrime(int n)
	    {
	        // Corner case
	        if (n <= 1)
	            return false;

	        // Check from 2 to n-1
//	        for (int i = 2; i < n; i++)
	        for (int i = 2; i*i <= n; i++)
	            if (n % i == 0)
	                return false;

	        return true;
	    }
}
			
		

