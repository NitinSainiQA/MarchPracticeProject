package PracticePackage;

public class ReverseOnlyConsonents {
	
	public static boolean isConsonent(char ch) {
		
		switch(ch) {
		case 'a' : return false;
		case 'e' : return false;
		case 'i' : return false;
		case 'o' : return false;
		case 'u' : return false;

		default : 		return true;
		}
	}

	public static void main(String[] args) {
		String str = "testing123";
		char[] crr = str.toCharArray();
		
		int left = 0;
		int right = crr.length-1;
		
		while(left < right) {
			if(!isConsonent(crr[left]) || !Character.isAlphabetic(crr[left])) {
				left++;
				continue;
			}
			if(!isConsonent(crr[right]) || !Character.isAlphabetic(crr[right])) {
				right--;
				continue;
			}
			else{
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
