package FibonacciHandsOn;

public class FibonacciRecursiveDP {

	static long[] memo;
	public static long fibonacci(int n) {

		memo = new long[n + 1];

		return fibMemo(n);

	}
	private static long fibMemo(int n) {

		if (n <= 1) return n;

		if (memo[n] != 0) return memo[n];
		memo[n] = fibMemo(n-1) + fibMemo(n-2);

		return memo[n];
	}


	public static void main(String[] args) {

		int n = 10;

		for (int i = 0; i < n; i++) {

			System.out.print(fibonacci(i) + " ");

		}

	}


}