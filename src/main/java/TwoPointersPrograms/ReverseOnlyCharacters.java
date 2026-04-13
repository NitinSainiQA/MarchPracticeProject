package TwoPointersPrograms;

public class ReverseOnlyCharacters {

	public static void main(String[] args) {
		String str = "a1b2c3d4e5";
		char[] crr = str.toCharArray();
		
		int left = 0;
		int right = crr.length-1;
		
		while(left < right) {
			if(!Character.isAlphabetic(crr[left])) {
				left++;
				continue;
			}
			if(!Character.isAlphabetic(crr[right])) {
				right--;
				continue;
			}
			else {
				char temp = crr[left];
				crr[left] = crr[right];
				crr[right] = temp;
				left++;
				right--;
			}
		}
		System.out.println(new String(crr));

	}

}
