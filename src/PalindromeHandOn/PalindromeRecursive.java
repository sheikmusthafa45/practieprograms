package PalindromeHandOn;

public class PalindromeRecursive {

	public static boolean isPalindrome(String str) {

		if(str == null) return false;

		if(str.length() <= 1) return true;
		str = str.toLowerCase();

		if(str.charAt(0) != str.charAt(str.length()-1)) {
			return false;

		}
		return isPalindrome(str.substring(1, str.length()-1));
	}

	public static void main(String[] args) {

		String str = "madam";

		System.out.println(str + " is palindrome: " + isPalindrome(str));

	}

}