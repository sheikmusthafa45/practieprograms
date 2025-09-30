package MediumProblems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;



public class EquivalentSubArrays {

   

    // 1. Iterative (Sliding Window) - O(n²)

    public static int iterative(int[] arr) {

        if (arr == null || arr.length == 0) return 0;

       

        int n = arr.length;

        int totalDistinct = getDistinctCount(arr);

        int count = 0;

       

        for (int i = 0; i < n; i++) {

            HashSet<Integer> set = new HashSet<>();

            for (int j = i; j < n; j++) {

                set.add(arr[j]);

                if (set.size() == totalDistinct) {

                    count++;

                }

            }

        }

        return count;

    }

   

    // 2. Recursive - O(2^n)

    public static int recursive(int[] arr) {

        if (arr == null || arr.length == 0) return 0;

        int totalDistinct = getDistinctCount(arr);

        return countSubArrays(arr, 0, arr.length - 1, totalDistinct);

    }

   

    private static int countSubArrays(int[] arr, int start, int end, int total) {

        if (start > end) return 0;

       

        HashSet<Integer> set = new HashSet<>();

        for (int i = start; i <= end; i++) {

            set.add(arr[i]);

        }

       

        int count = set.size() == total ? 1 : 0;

        return count + countSubArrays(arr, start + 1, end, total)

                    + countSubArrays(arr, start, end - 1, total);

    }

   

    // 3. HashSet Approach - O(n²)

    public static int hashSet(int[] arr) {

        if (arr == null || arr.length == 0) return 0;

       

        HashSet<Integer> distinctNums = new HashSet<>();

        for (int num : arr) distinctNums.add(num);

        int total = distinctNums.size();

        int count = 0;

       

        for (int i = 0; i < arr.length; i++) {

            HashSet<Integer> current = new HashSet<>();

            for (int j = i; j < arr.length; j++) {

                current.add(arr[j]);

                if (current.size() == total) {

                    count++;

                }

            }

        }

        return count;

    }

   

    // 4. Sorting Based - O(n log n)

    public static int sorting(int[] arr) {

        if (arr == null || arr.length == 0) return 0;

       

        int[] sorted = arr.clone();

        Arrays.sort(sorted);

        int distinctCount = 1;

       

        for (int i = 1; i < sorted.length; i++) {

            if (sorted[i] != sorted[i-1]) {

                distinctCount++;

            }

        }

       

        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            HashSet<Integer> window = new HashSet<>();

            for (int j = i; j < arr.length; j++) {

                window.add(arr[j]);

                if (window.size() == distinctCount) {

                    count++;

                }

            }

        }

        return count;

    }

   

    // 5. Frequency Map - O(n²)

    public static int frequency(int[] arr) {

        if (arr == null || arr.length == 0) return 0;

       

        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int num : arr) {

            freq.put(num, freq.getOrDefault(num, 0) + 1);

        }

        int total = freq.size();

        int count = 0;

       

        for (int i = 0; i < arr.length; i++) {

            HashMap<Integer, Integer> windowFreq = new HashMap<>();

            for (int j = i; j < arr.length; j++) {

                windowFreq.put(arr[j], windowFreq.getOrDefault(arr[j], 0) + 1);

                if (windowFreq.size() == total) {

                    count++;

                }

            }

        }

        return count;

    }

   

    // 6. HashMap Sliding Window - O(n)

    public static int hashMap(int[] arr) {

        if (arr == null || arr.length == 0) return 0;

       

        int totalDistinct = getDistinctCount(arr);

        HashMap<Integer, Integer> map = new HashMap<>();

        int count = 0;

        int start = 0;

       

        for (int end = 0; end < arr.length; end++) {

            map.put(arr[end], map.getOrDefault(arr[end], 0) + 1);

           

            while (map.size() == totalDistinct) {

                count += arr.length - end;

                map.put(arr[start], map.get(arr[start]) - 1);

                if (map.get(arr[start]) == 0) {

                    map.remove(arr[start]);

                }

                start++;

            }

        }

        return count;

    }

   

    // Helper method to get distinct count

    private static int getDistinctCount(int[] arr) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) set.add(num);

        return set.size();

    }

 

    public static void main(String[] args) {

        int[][] tests = {

            {1, 2, 1, 2, 3},

            {1, 1, 1},

            {1, 2, 3, 4},

            {2, 1, 2, 3, 2, 1},

            {1},

            {}

        };

 

        for (int[] arr : tests) {

            System.out.println("\nArray: " + Arrays.toString(arr));

            System.out.println("Iterative: " + iterative(arr));

            System.out.println("Recursive: " + recursive(arr));

            System.out.println("HashSet: " + hashSet(arr));

            System.out.println("Sorting: " + sorting(arr));

            System.out.println("Frequency: " + frequency(arr));

            System.out.println("HashMap: " + hashMap(arr));

        }

    }

}

