package EasyProblems;

import java.util.*;

 

public class MaxSumSubarrayLessThanX {

   

    // 1. Sliding Window (Most Efficient) - O(n)

    public static int slidingWindow(int[] arr, int x) {

        if (arr == null || arr.length == 0) return 0;

       

        int maxSum = 0;

        int currentSum = 0;

        int start = 0;

       

        for (int end = 0; end < arr.length; end++) {

            currentSum += arr[end];

           

            while (currentSum > x && start <= end) {

                currentSum -= arr[start];

                start++;

            }

           

            maxSum = Math.max(maxSum, currentSum);

        }

       

        return maxSum;

    }

 

    // 2. Two Pointer - O(n)

    public static int twoPointer(int[] arr, int x) {

        if (arr == null || arr.length == 0) return 0;

       

        int maxSum = 0;

        int currentSum = 0;

        int left = 0;

       

        for (int right = 0; right < arr.length; right++) {

            currentSum += arr[right];

           

            while (currentSum > x && left <= right) {

                currentSum -= arr[left];

                left++;

            }

           

            maxSum = Math.max(maxSum, currentSum);

        }

       

        return maxSum;

    }

 

    // 3. Binary Search with Prefix Sum - O(n log n)

    public static int binarySearch(int[] arr, int x) {

        if (arr == null || arr.length == 0) return 0;

       

        int n = arr.length;

        int[] prefixSum = new int[n + 1];

       

        // Calculate prefix sums

        for (int i = 0; i < n; i++) {

            prefixSum[i + 1] = prefixSum[i] + arr[i];

        }

       

        int maxSum = 0;

        for (int i = 0; i < n; i++) {

            int left = i, right = n;

            while (left < right) {

                int mid = left + (right - left) / 2;

                int sum = prefixSum[mid + 1] - prefixSum[i];

               

                if (sum <= x) {

                    maxSum = Math.max(maxSum, sum);

                    left = mid + 1;

                } else {

                    right = mid;

                }

            }

        }

       

        return maxSum;

    }

 

    // 4. HashMap Approach - O(n)

    public static int hashMap(int[] arr, int x) {

        if (arr == null || arr.length == 0) return 0;

       

        Map<Integer, Integer> sumMap = new HashMap<>();

        int maxSum = 0;

        int currentSum = 0;

       

        for (int num : arr) {

            currentSum += num;

           

            if (currentSum <= x) {

                maxSum = Math.max(maxSum, currentSum);

            }

           

            for (int prevSum : sumMap.keySet()) {

                if (currentSum - prevSum <= x) {

                    maxSum = Math.max(maxSum, currentSum - prevSum);

                }

            }

           

            sumMap.put(currentSum, sumMap.getOrDefault(currentSum, 0) + 1);

        }

       

        return maxSum;

    }

 

    // 5. Simple Recursive - O(2^n)

    public static int recursive(int[] arr, int x) {

        if (arr == null || arr.length == 0) return 0;

        return findMaxSum(arr, x, 0, 0);

    }

   

    private static int findMaxSum(int[] arr, int x, int index, int currentSum) {

        if (index == arr.length) {

            return currentSum <= x ? currentSum : 0;

        }

       

        int include = findMaxSum(arr, x, index + 1, currentSum + arr[index]);

        int exclude = findMaxSum(arr, x, index + 1, currentSum);

       

        return Math.max(include, exclude);

    }

 

    public static void main(String[] args) {

        // Test cases

        int[][] tests = {

            {1, 2, 3, 4, 5},

            {5, 4, 3, 2, 1},

            {2, 4, 1, 6, 3},

            {1},

            {}

        };

       

        int[] xValues = {10, 8, 7, 5, 3};

 

        for (int i = 0; i < tests.length; i++) {

            System.out.println("\nArray: " + Arrays.toString(tests[i]));

            System.out.println("x = " + xValues[i]);

            try {

                System.out.println("Sliding Window: " +

                    slidingWindow(tests[i], xValues[i]));

                System.out.println("Two Pointer: " +

                    twoPointer(tests[i], xValues[i]));

                System.out.println("Binary Search: " +

                    binarySearch(tests[i], xValues[i]));

                System.out.println("HashMap: " +

                    hashMap(tests[i], xValues[i]));

                System.out.println("Recursive: " +

                    recursive(tests[i], xValues[i]));

            } catch (Exception e) {

                System.out.println("Error processing this test case");

            }

        }

    }

}

 

 



 

 


       