package practice;

public class Naina {
public static void main(String[] args) {
	String s = "NainaNu";
//	StringBuffer sf =new StringBuffer(s);
//	StringBuffer ns = sf.reverse();
//	System.out.println(ns);
	
//	StringBuilder sb =new StringBuilder();
//	sb.append(s);
//	sb.reverse();
//	System.out.println(sb);
//	
	
//	String r = " ";
//	char ch ;
//	for(int i =0; i<s.length();i++)
//	{
//		ch =s.charAt(i);
//		r= ch+r;    
//		
//	}
//	System.out.println(r);
//	
	
	char[] ch = s.toCharArray();
	for(int i =ch.length-1; i>=0;i--)
		System.out.print(ch[i]);
	
	
}
}
