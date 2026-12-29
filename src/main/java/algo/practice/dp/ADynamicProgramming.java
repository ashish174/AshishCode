package algo.practice.dp;

/**
 * To use n space or n+1 space :- depends on whether O means 0th indexed element or 0 means no element(and 1 means 0th indexed elem)
 *      Use dp[n + 1] size array when you need to store a state at index n (0 means no element, 1 means element at index 0)
 *      Use dp[n] size array when O means 0th indexed element
 * Rule of thumb: Write down what dp[0] means and where the final answer lives.
 *      If your states run from dp[0] through dp[n], allocate n + 1.
 *      If they run through dp[n - 1], allocate n
 *
 * // Top-down (dp[n]): -1 means "not computed". Use solve(x) in the recurrence instead of dp[]
 * i.e. dp[n] = fib(n-1) + fib(n-2),
 * instead of dp[n] = dp(n-1) + dp(n-2) as dp[n-1] & dp[n-2] is not computed and is -1.
 * so each dependency is computed or retrieved from the memo before its value is used.
 *
 * //Bottom-up: Use tabulation[n] = tabulation[n - 1] + tabulation[n - 2] directly because both entries
 * have already been filled. *
 *
 *
 * The Algo solves a given complex problem by breaking it into sub-problems
 * and stores the results of sub-problems to avoid computing the same results again.
 * Problem must have these 2 properties:-
 *      1) Optimal Substructure :- The problem has a recursive definition. i.e. optimal solution of the problem can be obtained by optimal solutions of its sub-problems.
 *      2) Overlapping Sub-problems :-  solutions of same sub-problems are needed again and again
 *
 *      Important Note: Also, think about the base case, when value of m or n is 0. Then count should be some finite value like 1.
 *
 *
 *  It is similar to Divide & Conquer problem except one difference that the sub-problems in this case must be overlapping.
 *  In Divide & Conquer, sub-problems are distinct.
 *
 *       2) Overlapping Sub-problems
 *          - Memoization(Top Down) - (ON DEMAND) table is filled on demand
 *              sometimes avoid computing sub-problems that are not needed. Ex: LCS
 *              Note: Before filling check that memoization cell is empty so as to avoid overwrite
 *
 *          - Tabulation (Bottom Up) - starting from the first entry, all entries are filled one by one
 *               Unlike memoization, it dont have to make nested function calls(recursion).
 *              Tabulation computes all solution from base even if some sub-problem solution is not required.
 *              Even in best case, tabulation have to solve all sub-problems.
 *              Note: Before filling, No need to check if Tabulation cell is empty as we are building bottom up.
 *              Also, array size here is {m+1, n+1}, bcoz we need to store base(boundary) case.
 *
 *
 *    Note: Instead of using static variables, prefer to use class variables.
 *     public static int[][] tabulation;
 *     public static int[][] memoization;
 *
 *     ex:
 *
 *     int[][] memoization;
 *
 *     editDistance(int m, int n) {
 *         memoization = new int[m+1][n+1]
 *         doEditDistance(m, n, memoization);
 *     }
 *
 *     doEditDistance(int m, int n, int[][] memoization){
 *
 *     }
 *
 *
 * Optimal Substructure
 * dp[i][j] = <what this state represents>.
 *   i = <meaning of i>.
 *   j = <meaning of j>.
 *
 * Recurrence (valid for <range>):
 * dp[i][j] = <expression, with each choice or condition labeled>.
 *
 * Base cases: <initial states and their values>.
 * Answer: <which state to return or how to derive the result>.
 */
public class ADynamicProgramming {}
