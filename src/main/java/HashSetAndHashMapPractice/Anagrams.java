package HashSetAndHashMapPractice;

import java.util.HashMap;

public class Anagrams {

	public static void main(String[] args) {
		String str1 = "listen";
		String str2 = "silents";
		
		char[] first = str1.toLowerCase().toCharArray();
		char[] second = str2.toLowerCase().toCharArray();
		
		HashMap<Character , Integer> hm1 = new HashMap<>();
		HashMap<Character , Integer> hm2 = new HashMap<>();
		
		for(char c : first) {
			hm1.put(c, hm1.getOrDefault(c, 0)+1);
		}
		for(char c : second) {
			hm2.put(c, hm2.getOrDefault(c, 0)+1);
		}
		
		System.out.println(hm1);
		System.out.println(hm2);
		
		if(hm1.equals(hm2)) {
			System.out.println("Strings are anagram");
		}
		else {
			System.out.println("Strings are not anagram");
		}

	}

}
