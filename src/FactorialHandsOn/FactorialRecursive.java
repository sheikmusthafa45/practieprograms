package FactorialHandsOn;

import java.security.InvalidAlgorithmParameterException;

public class FactorialRecursive {
	public static long factorial (int n) throws InvalidAlgorithmParameterException {
		if (n<=0) {
			throw new InvalidAlgorithmParameterException();
		}
		if (n<=1)
			return 1;
		return n * factorial(n-1);

	}
	public static void main(String[] args) throws InvalidAlgorithmParameterException {
		int n=10;
		System.out.println("Factorial of " + n + ": " + factorial(n));
	}
}
