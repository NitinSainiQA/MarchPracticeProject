package PracticePackage;

import java.util.HashSet;

public class HashSetPractice {

	public static void main(String[] args) {
		String str = "nitin saini";
		
		HashSet<Character> hs = new HashSet<>();
		HashSet<Character> dup = new HashSet<>();
		
		for(char c : str.toCharArray()) {
			if (!hs.add(c)) {
				dup.add(c);
			}
		}
		System.out.println(hs);
		System.out.println(dup);

	}

}
