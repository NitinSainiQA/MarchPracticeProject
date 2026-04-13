package PracticePackage;

public class CountWordsInSentence {

	public static void main(String[] args) {
		String str = "hello nitin , i am indian , @indian , @lover , #trueIndian";
		//Remove Special characters
		str = str.replaceAll("[^a-zA-Z0-9]", " ");
		
		//spilt the words
		String[] words = str.trim().split("\\s+");
		System.out.println(words.length);
		
		for(String word : words) {
			System.out.println(word);
		}
		
		

	}

}
