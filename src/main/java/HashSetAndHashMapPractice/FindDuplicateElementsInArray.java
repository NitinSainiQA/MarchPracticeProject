package HashSetAndHashMapPractice;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class FindDuplicateElementsInArray {

	public static void main(String[] args) {
		int[] num = {1,2,3,4,5,1,234,1,2};
		
		Set<Integer> numset = new LinkedHashSet<>();
		Set<Integer> duplicate = new LinkedHashSet<>();
		for(int i : num) {
			if(! numset.add(i)) {
				duplicate.add(i);
			}
		}
		System.out.println("duplicate elements in array are : " + duplicate);
		
		System.out.println("set is  : " + numset);
		
		List<Integer> list = new ArrayList(duplicate);
		System.out.println(list.get(0));

	}

}
