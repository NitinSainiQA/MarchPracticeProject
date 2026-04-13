package PracticePackage;

public class ReeveseEachWord {

	public static void main(String[] args) {
		String str = "Nitin Saini ji";
		String[] strarr = str.split(" ");
		String rev = "";
		
		for(int i=strarr.length-1; i>=0; i--) {
			rev = rev + strarr[i] + " ";
		}
		
		System.out.println(rev.trim());
		
		
		
		

	}

}
