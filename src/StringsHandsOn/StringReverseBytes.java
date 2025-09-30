package StringsHandsOn;

public class StringReverseBytes {
	public static String reverseString(String str) {
		byte[] bytes = str.getBytes();
		byte[] result = new byte[bytes.length];
		
		
		
		for(int i=0; i<bytes.length; i++) {
			result[i]=bytes[bytes.length -1 -i];
		}
  return new String(result);	
	}
	public static void main(String[] args) {
		String str = "Musthafa";
		System.out.println("Reversed :" + reverseString(str));
	}

}
