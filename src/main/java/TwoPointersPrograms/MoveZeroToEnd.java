package TwoPointersPrograms;

public class MoveZeroToEnd {

	public static void main(String[] args) {
		String str = "102030405060708090";
		
		StringBuilder nonZero = new StringBuilder();
		StringBuilder zero = new StringBuilder();
		
		for(int i=0; i<=str.length()-1; i++) {
			if(str.charAt(i)!='0') {
				nonZero.append(str.charAt(i));
			}
			else{
				zero.append(str.charAt(i));
			}
		}
		System.out.println(nonZero.toString()+zero.toString());
	}

}
