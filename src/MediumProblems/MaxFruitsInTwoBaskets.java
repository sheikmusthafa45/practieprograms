package MediumProblems;



import java.util.*;



public class MaxFruitsInTwoBaskets {

  

   // 1. Iterative (Sliding Window) - O(n)

   public static int iterative(int[] fruits) {

       if (fruits == null || fruits.length == 0) return 0;

      

       HashMap<Integer, Integer> basket = new HashMap<>();

       int maxFruits = 0;

       int start = 0;

      

       for (int end = 0; end < fruits.length; end++) {

           basket.put(fruits[end], basket.getOrDefault(fruits[end], 0) + 1);

          

           while (basket.size() > 2) {

               int fruit = fruits[start];

               basket.put(fruit, basket.get(fruit) - 1);

               if (basket.get(fruit) == 0) {

                   basket.remove(fruit);

               }

               start++;

           }

           maxFruits = Math.max(maxFruits, end - start + 1);

       }

       return maxFruits;

   }

  

   // 2. Recursive - O(n)

   public static int recursive(int[] fruits) {

       if (fruits == null || fruits.length == 0) return 0;

       return findMaxFruits(fruits, 0, new HashMap<>());

   }

  

   private static int findMaxFruits(int[] fruits, int start,

                                  HashMap<Integer, Integer> basket) {

       if (start >= fruits.length) return 0;

       if (basket.size() > 2) return 0;

      

       // Include current fruit

       basket.put(fruits[start], basket.getOrDefault(fruits[start], 0) + 1);

       int includeLen = 1 + findMaxFruits(fruits, start + 1, basket);

      

       // Backtrack

       basket.put(fruits[start], basket.get(fruits[start]) - 1);

       if (basket.get(fruits[start]) == 0) {

           basket.remove(fruits[start]);

       }

      

       return includeLen;

   }

  

   // 3. HashSet - O(n)

   public static int hashSet(int[] fruits) {

       if (fruits == null || fruits.length == 0) return 0;

      

       HashSet<Integer> types = new HashSet<>();

       int maxFruits = 0;

       int start = 0;

      

       for (int end = 0; end < fruits.length; end++) {

           types.add(fruits[end]);

          

           while (types.size() > 2) {

               int fruit = fruits[start];

               boolean exists = false;

               for (int i = start + 1; i <= end; i++) {

                   if (fruits[i] == fruit) {

                       exists = true;

                       break;

                   }

               }

               if (!exists) {

                   types.remove(fruit);

               }

               start++;

           }

           maxFruits = Math.max(maxFruits, end - start + 1);

       }

       return maxFruits;

   }

  

   // 4. Sorting Based - O(n log n)

   public static int sorting(int[] fruits) {

       if (fruits == null || fruits.length == 0) return 0;

      

       int[] sortedFruits = fruits.clone();

       Arrays.sort(sortedFruits);

      

       int maxFruits = 0;

       int start = 0;

       HashSet<Integer> types = new HashSet<>();

      

       for (int end = 0; end < sortedFruits.length; end++) {

           types.add(sortedFruits[end]);

           while (types.size() > 2) {

               types.remove(sortedFruits[start++]);

           }

           maxFruits = Math.max(maxFruits, end - start + 1);

       }

       return maxFruits;

   }

  

   // 5. Frequency Map - O(n)

   public static int frequency(int[] fruits) {

       if (fruits == null || fruits.length == 0) return 0;

      

       HashMap<Integer, Integer> freq = new HashMap<>();

       int maxFruits = 0;

       int start = 0;

      

       for (int end = 0; end < fruits.length; end++) {

           freq.put(fruits[end], freq.getOrDefault(fruits[end], 0) + 1);

          

           while (freq.size() > 2) {

               int fruit = fruits[start];

               freq.put(fruit, freq.get(fruit) - 1);

               if (freq.get(fruit) == 0) {

                   freq.remove(fruit);

               }

               start++;

           }

           maxFruits = Math.max(maxFruits, end - start + 1);

       }

       return maxFruits;

   }

  

   // 6. HashMap with Count - O(n)

   public static int hashMap(int[] fruits) {

       if (fruits == null || fruits.length == 0) return 0;

      

       HashMap<Integer, Integer> count = new HashMap<>();

       int maxFruits = 0;

       int start = 0;

       int currentCount = 0;

      

       for (int end = 0; end < fruits.length; end++) {

           count.put(fruits[end], count.getOrDefault(fruits[end], 0) + 1);

           currentCount++;

          

           while (count.size() > 2) {

               int fruit = fruits[start];

               count.put(fruit, count.get(fruit) - 1);

               if (count.get(fruit) == 0) {

                   count.remove(fruit);

               }

               currentCount--;

               start++;

           }

           maxFruits = Math.max(maxFruits, currentCount);

       }

       return maxFruits;

   }



   public static void main(String[] args) {

       int[][] tests = {

           {1, 2, 1},              // Expected: 3

           {0, 1, 2, 2},           // Expected: 3

           {1, 2, 3, 2, 2},        // Expected: 4

           {3, 3, 3, 1, 2, 1, 1, 2, 3}, // Expected: 5

           {1},                     // Expected: 1

           {}                       // Expected: 0

       };



       for (int[] fruits : tests) {

           System.out.println("\nFruits: " + Arrays.toString(fruits));

           System.out.println("Iterative: " + iterative(fruits));

           System.out.println("Recursive: " + recursive(fruits));

           System.out.println("HashSet: " + hashSet(fruits));

           System.out.println("Sorting: " + sorting(fruits));

           System.out.println("Frequency: " + frequency(fruits));

           System.out.println("HashMap: " + hashMap(fruits));

       }

   }

}
