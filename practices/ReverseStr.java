package practices;

public class ReverseStr {
public static void main(String[]args) {
	String str= "shreya", nstr = " ";
	char c;
//	for(int i=0;i<str.length();i++)
//	{
//		c= str.charAt(i);
//		nstr =c+nstr;
//	}
//	System.out.println(nstr);
	
	char ch[] =str.toCharArray();
	for(int i=ch.length -1; i>=0;i--) {
		nstr += ch[i];
	}
	System.out.println(nstr);
}

	
}
