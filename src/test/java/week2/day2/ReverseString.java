package week2.day2;

public class ReverseString {

	public static void main(String[] args) {
		String companyName= "TestLeaf";
		char[] reverseString = companyName.toCharArray();
		for(int i = reverseString.length-1; i>=0; i--) {
			System.out.print(reverseString[i]);
		}
	}

}
