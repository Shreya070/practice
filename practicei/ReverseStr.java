package practicei;

public class ReverseStr {
  public static void main(String[] args) {
	String str = "madam";
//	String rev =  new StringBuilder(str).reverse().toString();
//	System.out.println(rev);
	
	String rev= "";
	for(int i = str.length()-1;i>=0;i--)
	{
		rev +=str.charAt(i);
	}
	System.out.println(rev);
	System.out.println(rev.equals(str));
}

}
