package FactorialHandsOn;

public class FactorialBinet {

	public static double stirlingFactorial(int n) {

		if (n < 0) return -1;
		if (n == 0 || n == 1) return 1;
		double e = Math.E;
		double pi = Math.PI;
		return Math.sqrt(2 * pi * n) * Math.pow((n / e), n);
	}

	public static long exactFactorial(int n) {
		if (n < 0) return -1;
		if (n == 0 || n == 1) return 1;
		long result = 1;
		for(int i = 2; i <= n; i++) {
			result *= i;

		}

		return result;

	}

	public static void main(String[] args) {
		System.out.println("Number | Exact Factorial | Stirling's Approximation");
		System.out.println("------------------------------------------------");
		for(int i = 1; i <= 10; i++) {
			System.out.printf("%d | %d | %.2f%n",i,exactFactorial(i),stirlingFactorial(i));

		}

	}

}

