package PalindromeHandOn;

public class PalindromeIterative {
	public static boolean isPalindrome(String str) {
		if(str == null) return false;
		str = str.toLowerCase();
		for(int i = 0; i < str.length()/2; i++) {
			if(str.charAt(i) != str.charAt(str.length()-1-i)) {
				return false;
			}

		}
		return true;

	}
	public static void main(String[] args) {
		String str = "madam";

		System.out.println(str + " is palindrome: " + isPalindrome(str));

	}

}