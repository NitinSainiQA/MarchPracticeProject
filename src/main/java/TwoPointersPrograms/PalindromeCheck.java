package TwoPointersPrograms;

public class PalindromeCheck {

	public static void main(String[] args) {
		String str = "Nitinji";
		str = str.toLowerCase();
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
		if(new String(crr).equals(str)) {
			System.out.println("string is palindrome");
		}
		else {
			System.out.println("string is not palindrome");
		}

	}

}
