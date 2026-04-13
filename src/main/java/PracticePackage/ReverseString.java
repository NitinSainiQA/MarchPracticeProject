package PracticePackage;

public class ReverseString {

	public static void main(String[] args) {
		String str = "nitin saini";
		char[] chr = str.toCharArray();
		String rev = "";
		
		for(int i=chr.length-1; i>=0; i--){
			rev = rev + chr[i];
		}
		System.out.println(new String(rev));
		

	}

}
