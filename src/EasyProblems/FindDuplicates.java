package EasyProblems;

import java.util.*;

public class FindDuplicates {
	public static List<Integer> findIterative(int[] arr) {
		List<Integer> duplicates = new ArrayList<>();
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j] && !duplicates.contains(arr[i])) {
					duplicates.add(arr[i]);
				}
			}
		}
		return duplicates;
	}
	public static List<Integer> findRecursive(int[] arr) {
		List<Integer> duplicates = new ArrayList<>();
		findDuplicatesRecursive(arr, 0, duplicates);
		return duplicates;
	}
	private static void findDuplicatesRecursive(int[] arr, int index,
			List<Integer> duplicates) {
		if (index >= arr.length) return;
		for (int i = index + 1; i < arr.length; i++) {
			if (arr[index] == arr[i] && !duplicates.contains(arr[index])) {
				duplicates.add(arr[index]);
				break;
			}
		}
		findDuplicatesRecursive(arr, index + 1, duplicates);
	}
	public static List<Integer> findWithSet(int[] arr) {
		List<Integer> duplicates = new ArrayList<>();
		Set<Integer> seen = new HashSet<>();
		for (int num : arr) {
			if (!seen.add(num) && !duplicates.contains(num)) {
				duplicates.add(num);
			}
		}
		return duplicates;
	}
	public static List<Integer> findWithSorting(int[] arr) {
		List<Integer> duplicates = new ArrayList<>();
		Arrays.sort(arr);
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] == arr[i-1] && !duplicates.contains(arr[i])) {
				duplicates.add(arr[i]);
			}
		}
		return duplicates;
	}
	public static List<Integer> findWithFrequency(int[] arr) {
		List<Integer> duplicates = new ArrayList<>();
		int[] freq = new int[1001]; 
		for (int num : arr) {
			freq[num]++;
			if (freq[num] == 2) {
				duplicates.add(num);
			}
		}
		return duplicates;
	}
	public static List<Integer> findWithMap(int[] arr) {
		List<Integer> duplicates = new ArrayList<>();
		Map<Integer, Integer> map = new HashMap<>();
		for (int num : arr) {
			map.put(num, map.getOrDefault(num, 0) + 1);
			if (map.get(num) == 2) {
				duplicates.add(num);
			}
		}
		return duplicates;
	}

	public static void main(String[] args) {
		int[][] tests = {
				{1, 2, 3, 1, 2, 4}
				//				{1, 1, 1, 1},
				//				{1, 2, 3, 4},
				//				{1, 2, 3, 3, 2, 1},
				//				{}
		};
		for (int[] arr : tests) {
			System.out.println("\nArray: " + Arrays.toString(arr));
			System.out.println("Iterative: " + findIterative(arr));
			System.out.println("Recursive: " + findRecursive(arr));
			System.out.println("HashSet: " + findWithSet(arr));
			System.out.println("Sorting: " + findWithSorting(arr.clone()));
			System.out.println("Frequency: " + findWithFrequency(arr));
			System.out.println("HashMap: " + findWithMap(arr));
		}

	}

}


