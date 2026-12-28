package algo.practice.dp.neetcode.singleDimension;

import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;

/**
 * You are given an integer array nums where nums[i] represents the amount of money the ith house has.
 * The houses are arranged in a straight line, i.e. the ith house is the neighbor of the (i-1)th and (i+1)th house.
 *
 * You are planning to rob money from the houses, but you cannot rob two adjacent houses because the
 * security system will automatically alert the police if two adjacent houses were both broken into.
 *
 * Return the maximum amount of money you can rob without alerting the police.
 *
 * Example 1:
 *
 * Input: nums = [1,1,3,3]
 *
 * Output: 4
 * Explanation: nums[0] + nums[2] = 1 + 3 = 4.
 *
 * Example 2:
 *
 * Input: nums = [2,9,8,3,6]
 *
 * Output: 16
 * Explanation: nums[0] + nums[2] + nums[4] = 2 + 8 + 6 = 16.
 *
 * Constraints:
 *
 * 1 <= nums.length <= 100
 * 0 <= nums[i] <= 100
 *
 *
 *
 * dp[n] = max loot you can get from first n houses [0,1,..(n-1)]
 * dp[n] = Max{
 *              dp[n-1] // skip nth house
 *              , nums[n-1] + dp[n-2] // rob nth house & skip n-1th house
*              }
*
 * Optimal Substructure
 * Definition: dp[i] is the maximum money you can rob from the first i houses.
 * Subproblems: The ith house is at index i - 1. You have two choices:
 *   - Skip it: keep dp[i - 1].
 *   - Rob it: skip its neighbor and add nums[i - 1] to dp[i - 2].
 * Recurrence: dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i - 1]), for i >= 2.
 * Base cases: dp[0] = 0 (no houses), dp[1] = nums[0] (one house).
 * Answer: dp[n], where n = nums.length.
 *
 */
@Slf4j
public class HouseRobber {
    public int rob(int[] nums) {
        if(nums == null || nums.length == 0){
            return 0;
        }
        int n = nums.length;
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        return findMaxLoot(nums, dp, n);
    }

    private int findMaxLoot(int[] nums, int[] dp, int n) {
        if (n == 0) return 0;
        if (n == 1) return nums[0];
        /*if(n==2){
            return Math.max(nums[0], nums[1]);
        }*/
        //if not initialized
        if(dp[n]==-1){
            dp[n] = Math.max(
                    findMaxLoot(nums, dp, n-1),     // skip house n-1
                    nums[n-1]+findMaxLoot(nums, dp, n-2));  // rob house n-1
        }
        return dp[n];
    }

    /*
     * The two-variable optimization applies to bottom-up DP.
     * Processing houses in order means each new result needs only the previous two results.
     * Once we compute the current result, we can discard the older one.
     *
     * You cannot use two-variable optimization for top down approach
     *
     * Bottom-up DP with constant space.
     * Each house has two choices: skip it (prevOne) or rob it (prevTwo + money).
     * Only the previous two DP values are needed, so after each house we shift
     * prevTwo = prevOne and prevOne = current.
     *
     * Time: O(n), the same as top-down memoization.
     * Auxiliary space: O(1). The loop uses a fixed number of int variables
     * regardless of how many houses there are. Top-down uses an O(n) memo array
     * and up to O(n) recursive stack frames. This loop avoids both allocations
     * and the risk of stack overflow on large inputs.
     */
    public int findMaxLootV2(int[] nums) {
        int prevTwo = 0;
        int prevOne = 0;

        for (int money : nums) {
            int skipCurrent = prevOne;
            int robCurrent = prevTwo + money;
            int current = Math.max(skipCurrent, robCurrent);

            // Shift only after computing current using both previous values.
            prevTwo = prevOne;
            prevOne = current;
        }

        return prevOne;
    }

    public static void main(String[] args){
        int[] nums = new int[] {2,9,8,3,6};
        log.info("Max Loot possible: {}", new HouseRobber().rob(nums));
    }
}
