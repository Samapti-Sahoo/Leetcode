class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i< n; i++){
            prefNums[i +1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];

        }

        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int j = 1; j <= n; j++) {
            for (int l = 0; l < j; l++) {
                long subCost = prefNums[j] * (prefCost[j] - prefCost[l]);
                long orderPenalty = (long) k * (prefCost[n] - prefCost[l]);
                dp[j] = Math.min(dp[j], dp[l] + subCost + orderPenalty);
            }
        }
        return dp[n];    
    }
}