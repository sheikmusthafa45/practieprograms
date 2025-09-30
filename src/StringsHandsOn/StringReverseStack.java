package StringsHandsOn;
import java.util.Stack;

public class StringReverseStack {
	public static String reverseString(String str) {
		Stack<Character> stack = new Stack<>();

		//push all char to stack 
		for (char c : str.toCharArray()) {
			stack.push(c);
		}

		//pop all charr and build string
		StringBuilder reversed = new StringBuilder();
		while(!stack.isEmpty()) {
			reversed.append(stack.pop());
		}

		return  reversed.toString();
	}


	public static void main(String[] args) {
		String str = "Musthafa";
		System.out.println("Reversed :" + reverseString(str));
	}
}
