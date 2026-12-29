package algo.practice.dp.neetcode.singleDimension;

/**
 * Given a string s, return the number of substrings within s that are palindromes.
 *
 * A palindrome is a string that reads the same forward and backward.
 *
 * Example 1:
 *
 * Input: s = "abc"
 *
 * Output: 3
 * Explanation: "a", "b", "c".
 *
 * Example 2:
 *
 * Input: s = "aaa"
 *
 * Output: 6
 * Explanation: "a", "a", "a", "aa", "aa", "aaa". Note that different substrings are counted as different palindromes even if the string contents are the same.
 *
 * Constraints:
 *
 * 1 <= s.length <= 1000
 * s consists of lowercase English letters.
 *
 *
 * For solution approach, refer LongestPalindromeSubString V3
 * Time complexity : O(n2)
 *
 *
 */
public class CountPalindromicSubstrings {
  /**
   *  Counts palindromic substrings by expanding around each possible center.
   *
   * Iterate over each character and consider it as centre of a possible palindrome.
   * So Consider each such element as centre of palindrome and expand outward on both side
   * 2 case: either it will have
   * - odd length palindrome : 1 centre
   * - even length palindrome : 2 centre
   *
   *  Time complexity : O(n2)
   */
  public int countSubstrings(String s) {
        int palindromesCount = 0;
        // Odd length: expand from one character, like 'b' in "aba".
        for(int i=0; i < s.length(); i++){
            int left = i, right = i;
            while(left >=0 && right < s.length() && s.charAt(left)==s.charAt(right)){
                //found odd length palindrome
                palindromesCount++;
                //expand pointers outwards
                left--;
                right++;
            }
        }

        // Even length: expand from two neighbors, like "bb" in "abba".
        for(int i=0; i<s.length();i++ ){
            int left = i, right = i+1;
            while(left>=0 && right < s.length() && s.charAt(left)==s.charAt(right)){
                //found even length palindrome
                palindromesCount++;
                //expand pointers outwards
                left--;
                right++;
            }
        }
        return palindromesCount;

    }
}
