package EasyProblems;

import java.util.*;



public class MaxSumSubarrayK {



	// 1. Sliding Window (Most Efficient) - O(n)

	public static int slidingWindow(int[] arr, int k) {

		if (arr == null || arr.length < k)

			return -1;



		int maxSum = 0;

		int windowSum = 0;



		// First window

		for (int i = 0; i < k; i++) {

			windowSum += arr[i];

		}

		maxSum = windowSum;



		// Slide window

		for (int i = k; i < arr.length; i++) {

			windowSum = windowSum + arr[i] - arr[i - k];

			maxSum = Math.max(maxSum, windowSum);

		}



		return maxSum;

	}



	// 2. Recursive Approach

	public static int recursive(int[] arr, int k) {

		if (arr == null || arr.length < k)

			return -1;

		return findMaxSum(arr, k, 0);

	}



	private static int findMaxSum(int[] arr, int k, int start) {

		if (start + k > arr.length)

			return Integer.MIN_VALUE;



		int sum = 0;

		for (int i = start; i < start + k; i++) {

			sum += arr[i];

		}



		return Math.max(sum, start + k < arr.length ?

				findMaxSum(arr, k, start + 1) :

					Integer.MIN_VALUE);

	}



	// 3. HashSet Approach (for unique sums)

	public static int hashSet(int[] arr, int k) {

		if (arr == null || arr.length < k)

			return -1;



		Set<Integer> sums = new HashSet<>();



		for (int i = 0; i <= arr.length - k; i++) {

			int sum = 0;

			for (int j = i; j < i + k; j++) {

				sum += arr[j];

			}

			sums.add(sum);

		}



		return sums.isEmpty() ? -1 : Collections.max(sums);

	}



	// 4. Sorting Approach

	public static int sorting(int[] arr, int k) {

		if (arr == null || arr.length < k)

			return -1;



		int[] sums = new int[arr.length - k + 1];



		// Calculate first sum

		int sum = 0;

		for (int i = 0; i < k; i++) {

			sum += arr[i];

		}

		sums[0] = sum;



		// Calculate remaining sums

		for (int i = 1; i <= arr.length - k; i++) {

			sums[i] = sums[i-1] - arr[i-1] + arr[i+k-1];

		}



		Arrays.sort(sums);

		return sums[sums.length - 1];

	}



	// 5. HashMap Approach

	public static int hashMap(int[] arr, int k) {

		if (arr == null || arr.length < k)

			return -1;



		Map<Integer, Integer> map = new HashMap<>();

		int maxSum = Integer.MIN_VALUE;

		int sum = 0;



		for (int i = 0; i < arr.length; i++) {

			sum += arr[i];



			if (i >= k - 1) {

				maxSum = Math.max(maxSum, sum);

				sum -= arr[i - (k - 1)];

			}

			map.put(i, sum);

		}



		return maxSum;

	}



	public static void main(String[] args) {

		// Test cases

		int[][] tests = {

				{1, 4, 2, 10, 2, 3, 1, 0, 20},

				{1, 4, 2, 10, 23, 3, 1, 0, 20},

				{100, 200, 300, 400},

				{1},

				{}

		};



		int[] kValues = {4, 3, 2, 1, 1};



		for (int i = 0; i < tests.length; i++) {

			System.out.println("\nArray: " + Arrays.toString(tests[i]));

			System.out.println("k = " + kValues[i]);

			System.out.println("Sliding Window: " +

                             slidingWindow(tests[i], kValues[i]));

			System.out.println("Recursive: " +

                             recursive(tests[i], kValues[i]));

			System.out.println("HashSet: " +

                             hashSet(tests[i], kValues[i]));

			System.out.println("Sorting: " +

                             sorting(tests[i], kValues[i]));

			System.out.println("HashMap: " +

                             hashMap(tests[i], kValues[i]));

		}

	}

}


