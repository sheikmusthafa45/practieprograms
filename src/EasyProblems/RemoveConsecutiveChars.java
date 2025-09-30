package EasyProblems;



import java.util.*;



public class RemoveConsecutiveChars {

  

   // 1. StringBuilder (Most Efficient) - O(n)

   public static String stringBuilder(String str) {

       if (str == null || str.length() <= 1) return str;

      

       StringBuilder sb = new StringBuilder();

       sb.append(str.charAt(0));

      

       for (int i = 1; i < str.length(); i++) {

           if (str.charAt(i) != str.charAt(i-1)) {

               sb.append(str.charAt(i));

           }

       }

      

       return sb.toString();

   }



   // 2. Two Pointer - O(n)

   public static String twoPointer(String str) {

       if (str == null || str.length() <= 1) return str;

      

       char[] chars = str.toCharArray();

       int writeIndex = 0;

      

       for (int readIndex = 1; readIndex < chars.length; readIndex++) {

           if (chars[readIndex] != chars[writeIndex]) {

               writeIndex++;

               chars[writeIndex] = chars[readIndex];

           }

       }

      

       return new String(chars, 0, writeIndex + 1);

   }



   // 3. Stack - O(n)

   public static String stack(String str) {

       if (str == null || str.length() <= 1) return str;

      

       Stack<Character> stack = new Stack<>();

       stack.push(str.charAt(0));

      

       for (int i = 1; i < str.length(); i++) {

           if (stack.isEmpty() || stack.peek() != str.charAt(i)) {

               stack.push(str.charAt(i));

           }

       }

      

       StringBuilder result = new StringBuilder();

       for (char c : stack) {

           result.append(c);

       }

       return result.toString();

   }



   // 4. Recursive - O(n)

   public static String recursive(String str) {

       if (str == null || str.length() <= 1) return str;

      

       if (str.charAt(0) == str.charAt(1)) {

           return recursive(str.substring(1));

       }

       return str.charAt(0) + recursive(str.substring(1));

   }



   // 5. HashSet to track positions - O(n)

   public static String hashSet(String str) {

       if (str == null || str.length() <= 1) return str;

      

       Set<Integer> skipIndices = new HashSet<>();

       StringBuilder result = new StringBuilder();

      

       for (int i = 0; i < str.length() - 1; i++) {

           if (str.charAt(i) == str.charAt(i + 1)) {

               skipIndices.add(i + 1);

           }

       }

      

       for (int i = 0; i < str.length(); i++) {

           if (!skipIndices.contains(i)) {

               result.append(str.charAt(i));

           }

       }

      

       return result.toString();

   }



   public static void main(String[] args) {

       String[] tests = {

           "aabb",

           "aabaa",

           "aaaa",

           "abcd",

           "a",

           "",

           null,

           "aabbcc",

           "aaabbbcc"

       };



       for (String str : tests) {

           System.out.println("\nInput: " + str);

           try {

               System.out.println("StringBuilder: " + stringBuilder(str));

               System.out.println("Two Pointer: " + twoPointer(str));

               System.out.println("Stack: " + stack(str));

               System.out.println("Recursive: " + recursive(str));

               System.out.println("HashSet: " + hashSet(str));

           } catch (Exception e) {

               System.out.println("Error processing this input");

           }

       }

   }

}