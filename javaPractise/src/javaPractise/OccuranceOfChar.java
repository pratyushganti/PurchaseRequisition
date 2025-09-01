package javaPractise;
import java.util.*;

public class OccuranceOfChar {
	public static void main(String[] args) {
		String s ="hello";
		Map<Character,Integer> countChar = new HashMap<>();
		char[] ch = s.toCharArray();
		for(char c : ch) {
			if(countChar.containsKey(c)) {
				countChar.put(c,countChar.get(c)+1);
			}else {
				countChar.put(c,1);
			}
		}
		System.out.println(countChar);
	}
}
