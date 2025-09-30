package FactorialHandsOn;
import java.math.BigInteger;


public class FactorialBigInteger {
	public static BigInteger factorial( int n) {
		if (n<0) {
			return BigInteger.ZERO;
			
		}
		if (n ==0 || n ==1) {
			return BigInteger.ONE;
			
		}
		BigInteger result = BigInteger.ONE;
		for (int i =2; i<=n; i++) {
			result = result.multiply(BigInteger.valueOf(i));
		}
				
		return result;
		
	}
	public static void main(String[] args) {
		
		
		
		int[] number = {0, 1, 5, 10, 20, 30, 50};
		for (int n : number) {
			System.out.println(n + "! =" + factorial(n));
		}

}
}
