package PracticePackage;

import java.util.HashSet;

public class CountDupicatesUsingCollection {

	public static void main(String[] args) {
		String str = "testnitin";
		
		HashSet<Character> hs = new HashSet<>();
		HashSet<Character> duplicate = new HashSet<>();
		
		for(char c : str.toCharArray()) {
			if(!hs.add(c)) {
			duplicate.add(c);
			}
		}
		System.out.println(hs);
		System.out.println(duplicate);
	}

}
