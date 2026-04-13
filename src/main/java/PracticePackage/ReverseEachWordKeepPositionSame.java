package PracticePackage;

public class ReverseEachWordKeepPositionSame {

	public static void main(String[] args) {
		String str = "hello delhi";
		String[] words = str.split("\\s+");
		String revstring = "";
		for(String word : words) {
			String rev = "";
			for(int i=word.length()-1; i>=0; i--) {
				rev = rev + word.charAt(i);
			}
			revstring = revstring + rev + " ";
		}
		System.out.println(new String(revstring).trim());
		

	}

}
