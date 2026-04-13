package TwoPointersPrograms;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {

	public static void main(String[] args) {
		int[] arr = {1,2,1,2,3,1,4,1,2,3,6};
		
		//this can be done using linkedHashSet
		Set<Integer> set = new LinkedHashSet<>();
		for(int i : arr) {
			set.add(i);
		}
		System.out.println(set);
		
	}

}
