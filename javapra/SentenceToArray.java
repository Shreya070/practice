package javapra;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SentenceToArray {
	 
	public static void main(String[] args) {
 
		String sentence = "A quick brown fox jumps over the lazy dog";
		List<String> word = new ArrayList<>(Arrays.asList(sentence.split(" ")));
		String[] words = word.toArray(String[]::new);
		System.out.println(Arrays.toString(words));
 
	}
 
}