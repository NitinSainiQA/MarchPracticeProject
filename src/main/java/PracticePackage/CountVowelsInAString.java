package PracticePackage;

public class CountVowelsInAString {
	
	public static boolean isVowel(char ch) {
		switch(Character.toLowerCase(ch)) {
		case 'a' : return true;
		case 'e' : return true;
		case 'i' : return true;
		case 'o' : return true;
		case 'u' : return true;
		default : return false;
		}
		
	}

	
	public static void main(String[] args) {
		String str = "HelloDelhi, Indian State , hello@nitinSainiJi!@#$%^&*()";
		char[] AllChar = str.toCharArray();
		int count=0;
		int ConsonentCount=0;
		int specialCharacterts=0;
		int spaceChar=0;
		
		for(int i=0; i<AllChar.length; i++) {
			if(isVowel(AllChar[i])) {
				count++;
				
			}
			if(Character.isLetter(AllChar[i])&&!isVowel(AllChar[i])) {
				ConsonentCount++;
			}
			if(!(Character.isLetterOrDigit(AllChar[i])) && !(Character.isSpaceChar(AllChar[i]))) {
				specialCharacterts++;
				System.out.print(AllChar[i]);
			}
			if(Character.isSpaceChar(AllChar[i])) {
				spaceChar++;
			}
		}
		System.out.println("Vowel count is : "+count);
		System.out.println("Consonent Count is : "+ConsonentCount);
		System.out.println("special Characterts Count is : "+specialCharacterts);
		System.out.println("spaceChar Count is : "+spaceChar);
		System.out.println("Total number od characters including space are : " +AllChar.length);
	}

}
