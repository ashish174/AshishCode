package algo.practice.dp.typeLIS;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;

/**
 *
 * Given a string s, return the longest substring of s that is a palindrome.
 * A palindrome is a string that reads the same forward and backward.
 * If there are multiple palindromic substrings that have the same length, return any one of them.
 *
 * Input: Given string :"forgeeksskeegfor",
 * Output: "geeksskeeg"
 *
 * Input: Given string :"Geeks",
 * Output: "ee"
 *
 * approach 1:
 * Iterate over each character and consider it as centre of a possible palindrome.
 * So Consider each such element as centre of palindrome and expand outward on both side
 * 2 case: either it will have
 * - odd length palindrome : 1 centre
 * - even length palindrome : 2 centre
 *
 *
 * dp approach:
 * dp[i][j] = true if the entire substring from i through j is a palindrome.
 * i = starting index of the substring, inclusive.
 * j = ending index of the substring, inclusive.
 *
 * For length j - i + 1 >= 3:
 * dp[i][j] = (s.charAt(i) == s.charAt(j))  // Both ends match.
 *            && dp[i + 1][j - 1]            // The middle is a palindrome.
 *
 * Base cases: dp[i][i] = true.
 *             dp[i][i + 1] = (s.charAt(i) == s.charAt(i + 1)).
 * Answer: Choose the longest range [i, j] with dp[i][j] == true
 *         and return s.substring(i, j + 1).
 *
 *
 */
@Slf4j
public class LongestPalindromeSubString {

    /**
     * Iterate over each character and consider it as centre of a possible palindrome.
     * So Consider each such element as centre of palindrome and expand outward on both side
     * 2 case: either it will have
     * - odd length palindrome : 1 centre
     * - even length palindrome : 2 centre
     *
     *
     * Finds the longest palindromic substring by expanding around each possible center.
     *
     * <p>For each index i, start with left = right = i for odd-length palindromes
     * such as "aba". Then start with left = i and right = i + 1 for even-length
     * palindromes such as "abba".
     *
     * <p>While both pointers are in bounds and their characters match, the range
     * from left through right is a palindrome. If its length exceeds the best
     * length so far, save its start and length. Then move both pointers outward.
     * After checking all centers, return the substring at the saved range.
     *
     * <p>Worst-case time is O(n²). Auxiliary space is O(1), excluding the result.
     *
     * @param s the input string
     * @return a longest palindromic substring, or an empty string if s is empty
     */
    public String longestPalindromeV3(String s) {
        int bestStart = 0;
        int bestLength = 0;

        // Odd length: expand from one character, like 'b' in "aba".
        for (int i = 0; i < s.length(); i++) {
            int left = i;
            int right = i;
            //boundary check && if outward elements are equal
            while (left >= 0 && right < s.length()
                    && s.charAt(left) == s.charAt(right)) {
                //Update substring if length is larger
                int lengthSoFar = right - left + 1;
                if (lengthSoFar > bestLength) {
                    bestStart = left;
                    bestLength = lengthSoFar;
                }
                //update pointers
                left--;
                right++;
            }

            // Even length: expand from two neighbors, like "bb" in "abba".
            left = i;
            right = i + 1;

            while (left >= 0 && right < s.length()
                    && s.charAt(left) == s.charAt(right)) {
                //Update substring if length is larger
                int length = right - left + 1;
                if (length > bestLength) {
                    bestStart = left;
                    bestLength = length;
                }
                //update pointers
                left--;
                right++;
            }
        }

        // Create the substring once. For an empty input, this returns "".
        return s.substring(bestStart, bestStart + bestLength);
    }



    /*
     * Optimal Substructure
     * Definition: dp[left][right] tells us whether the entire substring
     * from left through right (inclusive) is a palindrome.
     * Base cases: An empty substring or a single character is a palindrome.
     * Recurrence: The end characters must match, and the inner substring
     * from left + 1 through right - 1 must also be a palindrome.
     *
     *
     * i = starting index of the substring, inclusive.
     * j = ending index of the substring, inclusive.
     * dp[i][j] = true if the entire substring from i through j is a palindrome.
     *
     * For length j - i + 1 >= 3:
     * dp[i][j] = (s.charAt(i) == s.charAt(j))  // Both ends match.
     *            && dp[i + 1][j - 1]            // The middle is a palindrome.
     *
     * Base cases: dp[i][i] = true.
     *             dp[i][i + 1] = (s.charAt(i) == s.charAt(i + 1)).
     * Answer: Choose the longest range [i, j] with dp[i][j] == true
     *         and return s.substring(i, j + 1).
     *
     */
    public String longestPalindromeV2(String s) {
        int n = s.length();
        if (n <= 1) return s;

        // null = not computed, true = palindrome, false = not a palindrome.
        Boolean[][] dp = new Boolean[n][n];

        // Try longer substrings first. The first palindrome found is a longest one.
        for (int length = n; length >= 2; length--) {
            for (int left = 0; left <= n - length; left++) {
                int right = left + length - 1;

                if (isPalindrome(s, left, right, dp)) {
                    // Java's substring end index is exclusive.
                    return s.substring(left, right + 1);
                }
            }
        }

        // Every single character is a palindrome.
        return s.substring(0, 1);
    }

    private boolean isPalindrome(String s, int left, int right, Boolean[][] dp) {
        // left == right: one character. left > right: empty inner substring.
        if (left >= right) return true;

        if (dp[left][right] == null) {
            // Check the inner substring only when the two end characters match.
            dp[left][right] = s.charAt(left) == s.charAt(right)
                    && isPalindrome(s, left + 1, right - 1, dp);
        }

        return dp[left][right];
    }

    public static String longestPalindrome(String s) {
        if (StringUtils.isEmpty(s) || s.length() == 1) {
            return s;
        }
        int size = s.length();
        char[] strChar = s.toCharArray();
        char[] reverseStrChar = new StringBuilder(s).reverse().toString().toCharArray();
        int[][] dp = new int[size + 1][size + 1];
        int maxPalindromeSize = 0;
        int index_y = -1;

        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= size; j++) {
                if (reverseStrChar[i - 1] == strChar[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    if (maxPalindromeSize < dp[i][j]) {
                        maxPalindromeSize = dp[i][j];
                        index_y = j-1;
                    }
                }
            }
        }
        if (maxPalindromeSize != 0) {
            int st_index = index_y - maxPalindromeSize + 1;
            int end_index = index_y;
            log.info("Max Palindrome Size is {} from indx : {} ->  {}",maxPalindromeSize, st_index, end_index);
            return s.substring(st_index, end_index+1);
        }
        return null;
    }

    public static void main(String[] args) {
        String s = "babadab";
        String longestPalindrome = LongestPalindromeSubString.longestPalindrome(s);
        log.info("Longest Palindromic Subsequence for "+ s + " : "+ longestPalindrome);

        log.info("Longest palindrome length : {}", new LongestPalindromeSubString().longestPalindromelength(s));

    }


    public int longestPalindromelength(String s) {
        int n = s.length();
        int[][] memoization = new int[n+1][n+1];
        return findLPS(s, 1, n, memoization);
    }

    int findLPS(String s, int i, int j, int[][] memoization){
        if(i==j) {
            return 1;
        }
        if(memoization[i][j]==0) {
            if(s.charAt(i-1)==s.charAt(j-1)) {
                memoization[i][j] = 2 + findLPS(s, i+1, j-1, memoization);
            } else {
                memoization[i][j] = Math.max(findLPS(s, i+1, j, memoization), findLPS(s, i, j-1, memoization) );
            }
        }
        return memoization[i][j];
    }

}
