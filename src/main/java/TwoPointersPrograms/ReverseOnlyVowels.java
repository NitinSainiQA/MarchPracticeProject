package TwoPointersPrograms;

public class ReverseOnlyVowels {
	
	public static boolean isVowel(char ch) {
		switch(Character.toLowerCase(ch)) {
		case 'a' : return true;
		case 'e' : return true;
		case 'i' : return true;
		case 'o' : return true;
		case 'u' : return true;
		}
		return false;
	}

	public static void main(String[] args) {
		String str = "NitIn Saini ji !23 ad123 ad456#";
		char[] crr = str.toCharArray();
		
		int left =0;
		int right =crr.length-1;
		
		while(left < right) {
			if(!isVowel(crr[left])) {
				left++;
				continue;
			}
			if(!isVowel(crr[right])) {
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
