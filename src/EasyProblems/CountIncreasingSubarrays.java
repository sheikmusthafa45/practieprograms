package EasyProblems;
import java.util.*;
public class CountIncreasingSubarrays {
	public static int countIterative(int[] arr) {
		if (arr == null || arr.length <= 1) return 0;
		int count = 0;
		int len = 1;
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > arr[i-1]) {
				len++;
			} else {
				count += (len * (len - 1)) / 2;
				len = 1;
			}
		}
		count += (len * (len - 1)) / 2;
		return count;
	}
	public static int countRecursive(int[] arr) {
		if (arr == null || arr.length <= 1) return 0;
		return countHelper(arr, 0, arr.length);
	}
	private static int countHelper(int[] arr, int start, int end) {
		if (end - start <= 1) return 0;
		int count = 0;
		int len = 1;
		for (int i = start + 1; i < end; i++) {
			if (arr[i] > arr[i-1]) {
				len++;
			} else {
				count += (len * (len - 1)) / 2;
				len = 1;
			}
		}
		count += (len * (len - 1)) / 2;
		return count;
	}
	public static int countWithSet(int[] arr) {
		if (arr == null || arr.length <= 1) return 0;
		Set<String> set = new HashSet<>();
		for (int i = 0; i < arr.length - 1; i++) {
			StringBuilder sb = new StringBuilder();
			sb.append(arr[i]);
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] > arr[j-1]) {
					sb.append("," + arr[j]);
					set.add(sb.toString());
				} else {
					break;
				}
			}
		}
		return set.size();
	}

	public static int countWithMap(int[] arr) {
		if (arr == null || arr.length <= 1) return 0;
		Map<Integer, Integer> map = new HashMap<>();
		int len = 1;
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > arr[i-1]) {
				len++;
			} else {
				map.put(len, map.getOrDefault(len, 0) + 1);
				len = 1;
			}
		}
		map.put(len, map.getOrDefault(len, 0) + 1);
		int count = 0;
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			int length = entry.getKey();
			int freq = entry.getValue();
			if (length > 1) {
				count += freq * (length * (length - 1)) / 2;
			}
		}
		return count;
	}
	public static void main(String[] args) {
		int[][] tests = {
				{1, 2, 3, 4},
				{1, 2, 2, 4},
				{5, 4, 3, 2, 1},
				{1, 2, 3, 2, 4, 5},
				{1},
				{}

		};
		for (int[] arr : tests) {
			System.out.println("\nArray: " + Arrays.toString(arr));
			System.out.println("Iterative: " + countIterative(arr));
			System.out.println("Recursive: " + countRecursive(arr));
			System.out.println("HashSet: " + countWithSet(arr));
			System.out.println("HashMap: " + countWithMap(arr));
		}
	}
}


