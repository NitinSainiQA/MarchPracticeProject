package HashSetAndHashMapPractice;

import java.util.HashMap;

public class CountFrequencyOfWords {

	public static void main(String[] args) {
		String str = "hello ji hello ji nitin";
		str = str.toLowerCase().replaceAll("[^A-Za-z]"," ");
		//String[] words = str.split(" ");
		String[] words = str.trim().split("\\s+");
		
		HashMap<String,Integer> hm = new HashMap<>();
		for(String word : words) {
			hm.put(word, hm.getOrDefault(word, 0)+1);			
		}
		
		for(String word : hm.keySet()) {
			System.out.println(word +" : "+ hm.get(word));
		}

	}

}
