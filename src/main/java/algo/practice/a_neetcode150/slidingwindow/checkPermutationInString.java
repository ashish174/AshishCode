package algo.practice.a_neetcode150.slidingwindow;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * You are given two strings s1 and s2.
 * Return true if s2 contains a permutation of s1, or false otherwise. That means if a permutation of s1 exists as a substring of s2, then return true.
 * Both strings only contain lowercase letters.
 *
 * Example 1:
 * Input: s1 = "abc", s2 = "lecabee"
 * Output: true
 * Explanation: The substring "cab" is a permutation of "abc" and is present in "lecabee".
 *
 * Example 2:
 * Input: s1 = "abc", s2 = "lecaabee"
 * Output: false
 *
 * Constraints:
 * 1 <= s1.length, s2.length <= 10000
 */
public class checkPermutationInString {


    public boolean checkInclusionV2(String s1, String s2) {
        int windowSize = s1.length();
        if (windowSize > s2.length()) {
            return false;
        }

        int[] targetCount = new int[26];
        int[] windowCount = new int[26];

        for (int i = 0; i < windowSize; i++) {
            targetCount[s1.charAt(i) - 'a']++;
            windowCount[s2.charAt(i) - 'a']++;
        }

        if (Arrays.equals(targetCount, windowCount)) {
            return true;
        }

        for (int right = windowSize; right < s2.length(); right++) {
            int left = right - windowSize;
            windowCount[s2.charAt(left) - 'a']--;
            windowCount[s2.charAt(right) - 'a']++;

            if (Arrays.equals(targetCount, windowCount)) {
                return true;
            }
        }

        return false;
    }

    public boolean checkInclusionV1(String s1, String s2) {
        int windowSize = s1.length();
        if (windowSize > s2.length()) {
            return false;
        }

        Map<Character, Integer> required = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();

        for (int i = 0; i < windowSize; i++) {
            required.merge(s1.charAt(i), 1, Integer::sum);
        }

        int matches = 0;
        for (int right = 0; right < s2.length(); right++) {
            if (right >= windowSize) {
                char outgoing = s2.charAt(right - windowSize);
                matches += updateCount(outgoing, -1, required, window);
            }

            char incoming = s2.charAt(right);
            matches += updateCount(incoming, 1, required, window);

            if (right >= windowSize - 1 && matches == required.size()) {
                return true;
            }
        }

        return false;
    }

    private int updateCount(char character, int change,
                            Map<Character, Integer> required,
                            Map<Character, Integer> window) {
        Integer target = required.get(character);
        if (target == null) {
            return 0;
        }

        int previous = window.getOrDefault(character, 0);
        int current = previous + change;
        window.put(character, current);

        if (current == target) {
            return 1;
        }
        if (previous == target) {
            return -1;
        }
        return 0;
    }
}
