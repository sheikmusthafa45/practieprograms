package PalindromeHandOn;

public class PalindromeReverse {
	public static boolean isPalindrome(String str) {
		if(str == null) return false;
		str = str.toLowerCase();
		String reverse = new StringBuilder(str).reverse().toString();
		return str.equals(reverse);
	}


	public static void main(String[] args) {

		String str = "madam";

		System.out.println(str + " is palindrome: " + isPalindrome(str));

	}

}