
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        // Step 1: Build prefix sums
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {

            prefixNums[i + 1] =
                prefixNums[i] + nums[i];

            prefixCost[i + 1] =
                prefixCost[i] + cost[i];
        }

        long totalCost = prefixCost[n];

        // Step 2: DP array
        long[] dp = new long[n + 1];

        // Base case
        dp[0] = 0;

        // Step 3: Try every ending position
        for (int i = 1; i <= n; i++) {

            dp[i] = Long.MAX_VALUE;

            // Try every possible starting position
            for (int j = 0; j < i; j++) {

                long currentCost =
                    dp[j]
                    + prefixNums[i] * (prefixCost[i] - prefixCost[j])
                    + (long) k * (totalCost - prefixCost[j]);

                dp[i] = Math.min(dp[i], currentCost);
            }
        }

        return dp[n];
    }
}
