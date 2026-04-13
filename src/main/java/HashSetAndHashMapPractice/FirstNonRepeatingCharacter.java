package HashSetAndHashMapPractice;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatingCharacter {

	public static void main(String[] args) {
		String str = "hheell hheell hheell";
		str = str.toLowerCase();
		
		Map<Character,Integer> lhm = new LinkedHashMap<>();
		for(char c : str.toCharArray()) {
			lhm.put(c, lhm.getOrDefault(c, 0)+1);
		}
		System.out.println(lhm);
		
		boolean found = false;
		for(char c : lhm.keySet()) {
			if(lhm.get(c)==1) {
				System.out.println("first non repetitive character is : " + c +" : "+ lhm.get(c));
				found = true;
				break;
			}
		}
		if(found == false) {
			System.out.println("No unique character found in string");
		}

	}

}
