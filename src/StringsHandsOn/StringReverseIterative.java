package StringsHandsOn;

public class StringReverseIterative {
	public static String reverseString(String str) {
		String reversed = "";
		for (int i = str.length()-1; i>=0; i--) {
			
			reversed += str.charAt(i);
		}
		return reversed;
	}
		public static void main(String[] args) {
			String str = "Musthafa";
			System.out.println("Reversed: " + reverseString(str));
			
		}
		
		
		
		
	}
	


