package algo.practice.dp.neetcode.singleDimension;

import java.util.Arrays;

/**
 * You are given an array of integers cost where cost[i] is the cost of taking a step from the ith floor of a staircase.
 * After paying the cost, you can step to either the (i + 1)th floor or the (i + 2)th floor.
 *
 * You may choose to start at the index 0 or the index 1 floor.
 *
 * Return the minimum cost to reach the top of the staircase, i.e. just past the last index(n-1) in cost. you have to reach nth index
 *
 * Example 1:
 *
 * Input: cost = [1,2,3]
 *
 * Output: 2
 * Explanation: We can start at index = 1 and pay the cost of cost[1] = 2 and take two steps to reach the top. The total cost is 2.
 *
 * Example 2:
 *
 * Input: cost = [1,2,1,2,1,1,1]
 *
 * Output: 4
 *
 * Optimal Substructure
 * Definition: dp[i] is the minimum cost to reach floor i. You pay cost[i] when leaving floor i.
 * Subproblems: To reach floor i, the last move comes from floor i - 1 or i - 2.
 * Recurrence: dp[i] = min(dp[i - 1] + cost[i - 1], dp[i - 2] + cost[i - 2]), for i >= 2.
 * Base cases: dp[0] = dp[1] = 0 because you may start on either floor for free.
 * Answer: dp[n], where n = cost.length. Floor n is the top, one past the last index.
 */
public class ClimbingStairsMinCost {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        return findMinCostForClimbingStairs(cost, dp, n);
    }

    private int findMinCostForClimbingStairs(int[] cost, int[] dp, int stairNum) {
        // You can start on stair 0 or stair 1 for free.
        if(stairNum==0 || stairNum==1){
            return 0;
        }
        if(dp[stairNum] == -1){
            dp[stairNum] = Math.min(
                    cost[stairNum-1] + findMinCostForClimbingStairs(cost, dp, stairNum-1),
                    cost[stairNum-2] + findMinCostForClimbingStairs(cost, dp, stairNum-2)
            );
        }
        return dp[stairNum];
    }
}
