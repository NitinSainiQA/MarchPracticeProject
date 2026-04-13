package HashSetAndHashMapPractice;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesFromArray {

	public static void main(String[] args) {
		int[] arr = {1,2,3,4,1,2,4,1,3,412,2311,1,2};
		
		Set<Integer> set = new HashSet<>();
		for(int i : arr) {
			set.add(i);
		}
		System.out.println(set);

	}

}
