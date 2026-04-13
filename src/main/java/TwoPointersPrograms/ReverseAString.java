package TwoPointersPrograms;

public class ReverseAString {

	public static void main(String[] args) {
		String str = "Hello delhi";
		char[] crr = str.toCharArray();
		
		int left =0;
		int right = crr.length-1;
		
		while(left<right) {
			char temp = crr[left];
			crr[left] = crr[right];
			crr[right] = temp;
			left++;
			right--;			
		}
		System.out.println(new String(crr));

	}

}
