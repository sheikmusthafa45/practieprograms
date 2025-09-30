package MediumProblems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;



public class CountAnagrams {

   

    // 1. Iterative (Sliding Window) - O(n)

    public static int iterative(String text, String pattern) {

        if (text == null || pattern == null || text.length() < pattern.length())

            return 0;

           

        int[] patternFreq = new int[26];

        int[] windowFreq = new int[26];

        int count = 0;

       

        // Count pattern frequencies

        for (char c : pattern.toCharArray()) {

            patternFreq[c - 'a']++;

        }

       

        // First window

        for (int i = 0; i < pattern.length(); i++) {

            windowFreq[text.charAt(i) - 'a']++;

        }

       

        if (Arrays.equals(patternFreq, windowFreq)) count++;

       

        // Slide window

        for (int i = pattern.length(); i < text.length(); i++) {

            windowFreq[text.charAt(i) - 'a']++;

            windowFreq[text.charAt(i - pattern.length()) - 'a']--;

           

            if (Arrays.equals(patternFreq, windowFreq)) count++;

        }

       

        return count;

    }

 

    // 2. Recursive - O(n)

    public static int recursive(String text, String pattern) {

        if (text == null || pattern == null || text.length() < pattern.length())

            return 0;

           

        return countAnagramsRecursive(text, pattern, 0,

                                    createFreqArray(pattern));

    }

   

    private static int countAnagramsRecursive(String text, String pattern,

                                            int start, int[] patternFreq) {

        if (start > text.length() - pattern.length())

            return 0;

           

        int[] windowFreq = new int[26];

        for (int i = 0; i < pattern.length(); i++) {

            windowFreq[text.charAt(start + i) - 'a']++;

        }

       

        int count = Arrays.equals(patternFreq, windowFreq) ? 1 : 0;

        return count + countAnagramsRecursive(text, pattern, start + 1, patternFreq);

    }

 

    // 3. HashSet Approach - O(n)

    public static int hashSet(String text, String pattern) {

        if (text == null || pattern == null || text.length() < pattern.length())

            return 0;

           

        Set<String> anagrams = new HashSet<>();

        char[] patternArr = pattern.toCharArray();

        Arrays.sort(patternArr);

        String sortedPattern = new String(patternArr);

        int count = 0;

       

        for (int i = 0; i <= text.length() - pattern.length(); i++) {

            String window = text.substring(i, i + pattern.length());

            char[] windowArr = window.toCharArray();

            Arrays.sort(windowArr);

            String sortedWindow = new String(windowArr);

           

            if (sortedWindow.equals(sortedPattern)) {

                count++;

                anagrams.add(window);

            }

        }

       

        return count;

    }

 

    // 4. Sorting Based - O(n * k log k)

    public static int sorting(String text, String pattern) {

        if (text == null || pattern == null || text.length() < pattern.length())

            return 0;

           

        char[] patternArr = pattern.toCharArray();

        Arrays.sort(patternArr);

        String sortedPattern = new String(patternArr);

        int count = 0;

       

        for (int i = 0; i <= text.length() - pattern.length(); i++) {

            String window = text.substring(i, i + pattern.length());

            char[] windowArr = window.toCharArray();

            Arrays.sort(windowArr);

           

            if (new String(windowArr).equals(sortedPattern)) {

                count++;

            }

        }

       

        return count;

    }

 

    // 5. Frequency Map - O(n)

    public static int frequency(String text, String pattern) {

        if (text == null || pattern == null || text.length() < pattern.length())

            return 0;

           

        Map<Character, Integer> patternFreq = new HashMap<>();

        Map<Character, Integer> windowFreq = new HashMap<>();

        int count = 0;

       

        // Pattern frequency

        for (char c : pattern.toCharArray()) {

            patternFreq.put(c, patternFreq.getOrDefault(c, 0) + 1);

        }

       

        // First window

        for (int i = 0; i < pattern.length(); i++) {

            char c = text.charAt(i);

            windowFreq.put(c, windowFreq.getOrDefault(c, 0) + 1);

        }

       

        if (windowFreq.equals(patternFreq)) count++;

       

        // Slide window

        for (int i = pattern.length(); i < text.length(); i++) {

            char addChar = text.charAt(i);

            char removeChar = text.charAt(i - pattern.length());

           

            windowFreq.put(addChar, windowFreq.getOrDefault(addChar, 0) + 1);

            windowFreq.put(removeChar, windowFreq.get(removeChar) - 1);

           

            if (windowFreq.get(removeChar) == 0) {

                windowFreq.remove(removeChar);

            }

           

            if (windowFreq.equals(patternFreq)) count++;

        }

       

        return count;

    }

 

    // 6. HashMap (Optimized) - O(n)

    public static int hashMap(String text, String pattern) {

        if (text == null || pattern == null || text.length() < pattern.length())

            return 0;

           

        Map<Character, Integer> map = new HashMap<>();

        int count = 0;

        int matched = 0;

       

        // Pattern frequency

        for (char c : pattern.toCharArray()) {

            map.put(c, map.getOrDefault(c, 0) + 1);

        }

       

        for (int i = 0; i < text.length(); i++) {

            char c = text.charAt(i);

           

            if (map.containsKey(c)) {

                map.put(c, map.get(c) - 1);

                if (map.get(c) == 0) matched++;

            }

           

            if (i >= pattern.length()) {

                char removeChar = text.charAt(i - pattern.length());

                if (map.containsKey(removeChar)) {

                    if (map.get(removeChar) == 0) matched--;

                    map.put(removeChar, map.get(removeChar) + 1);

                }

            }

           

            if (matched == map.size()) count++;

        }

       

        return count;

    }

   

    // Helper method to create frequency array

    private static int[] createFreqArray(String str) {

        int[] freq = new int[26];

        for (char c : str.toCharArray()) {

            freq[c - 'a']++;

        }

        return freq;

    }

 

    public static void main(String[] args) {

        String[][] tests = {

            {"forxxorfxdofr", "for"},

            {"aabaabaa", "aaba"},

            {"abc", "abc"},

            {"aaa", "a"},

            {"", "abc"}

        };

 

        for (String[] test : tests) {

            System.out.println("\nText: " + test[0] + ", Pattern: " + test[1]);

            System.out.println("Iterative: " + iterative(test[0], test[1]));

            System.out.println("Recursive: " + recursive(test[0], test[1]));

            System.out.println("HashSet: " + hashSet(test[0], test[1]));

            System.out.println("Sorting: " + sorting(test[0], test[1]));

            System.out.println("Frequency: " + frequency(test[0], test[1]));

            System.out.println("HashMap: " + hashMap(test[0], test[1]));

        }

    }

}

