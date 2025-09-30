package logicalp;

//write a proigram to print below pattern
//
//
//
//Example:
//Input: n= 5
//output:    
//1
//11
//21
//1211
//111221

public class Pattern {
	public static void main(String[] args) {
		int n=6;
		String term ="1";
		for(int i=0;i<n;i++) {

			System.out.println(term);
			term =getNext(term);
		}
	}

	private static String getNext(String term) {
		StringBuilder next =new StringBuilder();

		int count = 1;
		char ch =term.charAt(0);

		for(int i=1; i<term.length();i++) {
			if(term.charAt(i)== ch) {
				count++;

			}
			else {
				next.append(count).append(ch);
				ch =term.charAt(i);
				count =1;
			}
		}
		next.append(count).append(ch);

		return next.toString();

	}
}