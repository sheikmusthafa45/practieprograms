package FactorialHandsOn;

public class FactorialIterative {
	public static long Factorial (int n) {
		long result  = 1;
		for ( int i =2; i <=n; i++)
			result *= i;
		return result;

	}
	public static void main(String[] args) {
		int n=10;
		System.out.println("Factorial of " + n + "; " + Factorial(n));

	}

}
