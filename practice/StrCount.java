package practice;

import java.util.Arrays;

public class StrCount {
	
//		String s = "aadbjhbfwerree";
//		int count = 0;
//
//		char[] ch = s.toCharArray();
//		for (int i = 0; i < s.length(); i++) {
//			for (int j = i + 1; j < s.length(); j++) {
//
//				if (ch[i] == ch[j])
//					count++;	
//			}
//			System.out.println(ch[i] + " total no " + (count));
//
//		}
//		
//
//	}
//		 String s="mmababctamantlslmag";
//		    int distinct = 0 ;
//
//		    for (int i = 0; i < s.length(); i++) {
//
//		        for (int j = 0; j < s.length(); j++) {
//
//		            if(s.charAt(i)==s.charAt(j))
//		            {
//		                distinct++;
//
//		            }
//		        }  
//		        
//		        System.out.println(s.charAt(i)+"--"+distinct);
//		        String d=String.valueOf(s.charAt(i)).trim();
//		        s=s.replaceAll(d,"");
//		        distinct = 0;
//
//		    }
		

		    static void printDuplicates(String s) {

		        // Convert string to character array
		        char[] arr = s.toCharArray();

		        // Sort the string to group same characters together
		        Arrays.sort(arr);

		        // Traverse the sorted string to count duplicates
		        for (int i = 0; i < arr.length;) {

		            int count = 1;

		            // Count occurrences of current character
		            while (i + count < arr.length && arr[i] == arr[i + count]) {
		                count++;
		            }

		            // If count > 1, print the character and its count
		            if (count > 1) {
		                System.out.print("['" + arr[i] + "', " + count + "], ");
		            }

		            // Move to the next different character
		            i += count;
		        }
		    }

		    public static void main(String[] args) {

		        String s = "geeksforgeeks";

		        printDuplicates(s);
		    }
	}
