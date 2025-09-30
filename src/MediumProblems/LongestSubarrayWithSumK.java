package MediumProblems;



import java.util.*;



public class LongestSubarrayWithSumK {



	// 1. Iterative (Sliding Window) - O(n)

	public static int iterative(int[] arr, int k) {

		if (arr == null || arr.length == 0) return 0;



		int maxLen = 0;

		int sum = 0;

		int start = 0;



		for (int end = 0; end < arr.length; end++) {

			sum += arr[end];



			while (sum > k && start <= end) {

				sum -= arr[start++];

			}



			if (sum == k) {

				maxLen = Math.max(maxLen, end - start + 1);

			}

		}

		return maxLen;

	}



	// 2. Recursive - O(2^n)

	public static int recursive(int[] arr, int k) {

		if (arr == null || arr.length == 0) return 0;

		return findLongestRecursive(arr, k, 0, arr.length - 1);

	}



	private static int findLongestRecursive(int[] arr, int k, int start, int end) {

		if (start > end) return 0;



		int sum = 0;

		for (int i = start; i <= end; i++) {

			sum += arr[i];

		}



		if (sum == k) return end - start + 1;



		return Math.max(

				findLongestRecursive(arr, k, start + 1, end),

				findLongestRecursive(arr, k, start, end - 1)

				);

	}



	// 3. HashSet Approach - O(n²)

	public static int hashSet(int[] arr, int k) {

		if (arr == null || arr.length == 0) return 0;



		Set<Integer> sums = new HashSet<>();

		int maxLen = 0;



		for (int i = 0; i < arr.length; i++) {

			int sum = 0;

			for (int j = i; j < arr.length; j++) {

				sum += arr[j];

				if (sum == k) {

					maxLen = Math.max(maxLen, j - i + 1);

				}

				sums.add(sum);

			}

		}

		return maxLen;

	}



	// 4. Sorting Approach (with prefix sum) - O(n log n)

	public static int sorting(int[] arr, int k) {

		if (arr == null || arr.length == 0) return 0;



		int n = arr.length;

		int[] prefixSum = new int[n];

		prefixSum[0] = arr[0];



		for (int i = 1; i < n; i++) {

			prefixSum[i] = prefixSum[i-1] + arr[i];

		}



		int maxLen = 0;

		for (int i = 0; i < n; i++) {

			for (int j = i; j < n; j++) {

				int sum = prefixSum[j] - (i > 0 ? prefixSum[i-1] : 0);

				if (sum == k) {

					maxLen = Math.max(maxLen, j - i + 1);

				}

			}

		}

		return maxLen;

	}



	// 5. Frequency Map - O(n)

	public static int frequency(int[] arr, int k) {

		if (arr == null || arr.length == 0) return 0;



		Map<Integer, Integer> freq = new HashMap<>();

		int sum = 0;

		int maxLen = 0;



		// Add 0 sum at index -1

		freq.put(0, -1);



		for (int i = 0; i < arr.length; i++) {

			sum += arr[i];



			if (freq.containsKey(sum - k)) {

				maxLen = Math.max(maxLen, i - freq.get(sum - k));

			}



			if (!freq.containsKey(sum)) {

				freq.put(sum, i);

			}

		}

		return maxLen;

	}



	// 6. HashMap Approach - O(n)

	public static int hashMap(int[] arr, int k) {

		if (arr == null || arr.length == 0) return 0;



		Map<Integer, Integer> map = new HashMap<>();

		int sum = 0;

		int maxLen = 0;

		map.put(0, -1);



		for (int i = 0; i < arr.length; i++) {

			sum += arr[i];



			if (map.containsKey(sum - k)) {

				maxLen = Math.max(maxLen, i - map.get(sum - k));

			}



			if (!map.containsKey(sum)) {

				map.put(sum, i);

			}

		}

		return maxLen;

	}



	public static void main(String[] args) {

		int[][] tests = {

				{10, 5, 2, 7, 1, 9},

				{-5, 8, -14, 2, 4, 12},

				{1, 2, 3, 4, 5},

				{1, 1, 1, 1},

				{-1, -1, 2},

				{}

		};



		int[] kValues = {15, 0, 5, 2, 0, 1};



		for (int i = 0; i < tests.length; i++) {

			System.out.println("\nArray: " + Arrays.toString(tests[i]));

			System.out.println("K = " + kValues[i]);



			try {

				// Only use iterative for positive numbers

				if (isAllPositive(tests[i])) {

					System.out.println("Iterative: " +

                        iterative(tests[i], kValues[i]));

				}

				System.out.println("Recursive: " +

                    recursive(tests[i], kValues[i]));

				System.out.println("HashSet: " +

                    hashSet(tests[i], kValues[i]));

				System.out.println("Sorting: " +

                    sorting(tests[i], kValues[i]));

				System.out.println("Frequency: " +

                    frequency(tests[i], kValues[i]));

				System.out.println("HashMap: " +

                    hashMap(tests[i], kValues[i]));

			} catch (Exception e) {

				System.out.println("Error for this test case");

			}

		}

	}



	private static boolean isAllPositive(int[] arr) {

		if (arr == null || arr.length == 0) return false;

		for (int num : arr) {

			if (num <= 0) return false;

		}

		return true;

	}

}




















