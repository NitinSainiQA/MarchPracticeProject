package PracticePackage;

import java.util.HashMap;

public class HashMapPractice {
	public static void main(String [] args) {
		
		String str = "nitin";
		HashMap<Character,Integer> hm = new HashMap<>();
		
		for(char c : str.toCharArray()) {
			hm.put(c, hm.getOrDefault(c, 0)+1);
		}
		System.out.println(hm);
		
		for(char c : hm.keySet()) {
			System.out.println(c +" : "+ hm.get(c));
		}
		
	}

}
