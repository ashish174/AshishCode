package algo.practice.dp.neetcode.singleDimension;

/**
 * A string consisting of uppercase english characters can be encoded to a number using the following mapping:
 *
 * 'A' -> "1"
 * 'B' -> "2"
 * ...
 * 'Z' -> "26"
 * To decode a message, digits must be grouped and then mapped back into letters using the reverse of the mapping above. There may be multiple ways to decode a message. For example, "1012" can be mapped into:
 *
 * "JAB" with the grouping (10 1 2)
 * "JL" with the grouping (10 12)
 * The grouping (1 01 2) is invalid because 01 cannot be mapped into a letter since it contains a leading zero.
 *
 * Given a string s containing only digits, return the number of ways to decode it. You can assume that the answer fits in a 32-bit integer.
 *
 * Example 1:
 *
 * Input: s = "12"
 *
 * Output: 2
 *
 * Explanation: "12" could be decoded as "AB" (1 2) or "L" (12).
 * Example 2:
 *
 * Input: s = "01"
 *
 * Output: 0
 * Explanation: "01" cannot be decoded because "01" cannot be mapped into a letter.
 *
 * Constraints:
 * 1 <= s.length <= 100
 * s consists of digits
 *
 *
 *  * Optimal Substructure — Decode Ways
 *  * dp[i] = number of ways to decode the first i digits of s.
 *  *   i = prefix length. The last digit of this prefix is at index i - 1.
 *  *   At any i, You can either pick single character(1-9) or double character(10-26)
 *
 *  *
 *  * Optimal Substructure — Decode Ways (Top-Down)
 *  * dp[n] = number of ways to decode the first n digits of s.
 *  *   n = remaining prefix length. The last digit of this prefix is s.charAt(n - 1).
 *  *
 *  * For n >= 2:
 *  * dp[n] = (dp[n - 1] if the last digit is '1' through '9', otherwise 0)
 *  *       + (dp[n - 2] if the last two digits form "10" through "26", otherwise 0).
 *  *
 *  * Base cases:
 *  *   dp[0] = 1. All digits have been consumed, completing one valid decoding.
 *  *   dp[1] = 0 if s.charAt(0) == '0', otherwise 1.
 *  *
 *  * Top-down: Start at n = s.length(). Recursively compute each valid branch
 *  * using the same string and a shorter prefix length. Cache their sum in dp[n].
 *  * Answer: dp[s.length()].
 *
 *
 */
public class Decode {
  /**
   * You can either pick single character(1-9) or double character(10-26)
   *
   *  * Optimal Substructure — Decode Ways (Top-Down)
   *  * dp[n] = number of ways to decode the first n digits of s.
   *  *   n = remaining prefix length. The last digit of this prefix is s.charAt(n - 1).
   *  *
   *  * For n >= 2:
   *  * dp[n] = (dp[n - 1] if the last digit is '1' through '9', otherwise 0)
   *  *       + (dp[n - 2] if the last two digits form "10" through "26", otherwise 0).
   *  *
   *  * Base cases:
   *  *   dp[0] = 1. All digits have been consumed, completing one valid decoding.
   *  *   dp[1] = 0 if s.charAt(0) == '0', otherwise 1.
   *  *
   *  * Top-down: Start at n = s.length(). Recursively compute each valid branch
   *  * using the same string and a shorter prefix length. Cache their sum in dp[n].
   *  * Answer: dp[s.length()].
   *
   * @param s
   * @return
   */
  public int numDecodings(String s) {
        // Check for null before calling s.length().
        if (s == null) return 0;

        int n = s.length();
        int[] dp = new int[n + 1];
        java.util.Arrays.fill(dp, -1);
        return findNumOfDecodingsV2(s, dp, n);
    }

    private int findNumOfDecodingsV2(String s, int[] dp, int n) {
        // dp[n] is the number of ways to decode the first n digits.
        if (n == 0) return 1;  // All digits consumed: one completed decoding.
        if (n == 1) return s.charAt(0) == '0' ? 0 : 1; // check 2nd last digit is non zero, then return 1

        if (dp[n] == -1) {
            char last = s.charAt(n - 1);
            char previous = s.charAt(n - 2);

            int singleDigitWays = 0;
            //Single character: must not be 0
            if (last != '0') {
                singleDigitWays = findNumOfDecodingsV2(s, dp, n - 1);
            }

            int twoDigitWays = 0;
            //double character : 10-26
            if (previous == '1' || (previous == '2' && last <= '6')) {
                twoDigitWays = findNumOfDecodingsV2(s, dp, n - 2);
            }

            dp[n] = singleDigitWays + twoDigitWays;
        }

        return dp[n];
    }


    /**
     * Counts the ways to decode a digit string using the mapping 1 = A through 26 = Z.
     *
     * <p><b>Optimal substructure</b></p>
     * <pre>
     * dp[i] = number of ways to decode the first i digits of s.
     *   i = prefix length, so the last digit is at index i - 1.
     *
     * For i >= 2:
     * dp[i] = (dp[i - 1] if the last digit is 1 through 9, otherwise 0)
     *       + (dp[i - 2] if the last two digits form 10 through 26, otherwise 0).
     *
     * Base cases: dp[0] = 1 (one way to decode an empty prefix).
     *             dp[1] = 0 if the first digit is '0', otherwise 1.
     * Answer: dp[s.length()].
     * </pre>
     *
     * @param s a string containing only digits
     * @return the number of valid decodings
     */
    public int numDecodingsV1(String s) {
        int n = s.length();
        int[] tabulation = new int[n + 1];
        tabulation[0] = 1;

        for (int i = 1; i <= n; i++) {
            char last = s.charAt(i - 1);

            // Use the last digit as one letter. A zero cannot stand alone.
            if (last != '0') {
                tabulation[i] += tabulation[i - 1];
            }

            // Use the last two digits as one letter: 10–19 or 20–26.
            if (i >= 2) {
                char previous = s.charAt(i - 2);
                if (previous == '1' || (previous == '2' && last <= '6')) {
                    tabulation[i] += tabulation[i - 2];
                }
            }
        }

        return tabulation[n];
    }

}
