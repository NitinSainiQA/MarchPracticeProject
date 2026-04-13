package HashSetAndHashMapPractice;

import java.util.HashMap;

public class CountFrequencyOfLetters {

	public static void main(String[] args) {
		String str = "helloji nitin saini sahab";
		
		HashMap<Character,Integer> hm = new HashMap<>();
		
		for(char c : str.toCharArray()) {
			if(c ==' ')continue;
			hm.put(c, hm.getOrDefault(c, 0)+1);
		}
		System.out.println(hm);
		
		for(char c : hm.keySet()) {
			if(c == ' ') {
				continue;
			}
			else {
			System.out.print(c + " : " + hm.get(c));
			}
		}

	}

}
