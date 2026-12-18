class Solution {
    public int minCost(int[][] costs) {
        int n = costs.length;
        int[][] dp = new int[n][3];
        dp[0] = costs[0].clone();

        for(int h = 1; h < n; h++) {
            dp[h][0] = costs[h][0] + Math.min(dp[h-1][1], dp[h-1][2]);
            dp[h][1] = costs[h][1] + Math.min(dp[h-1][0], dp[h-1][2]);
            dp[h][2] = costs[h][2] + Math.min(dp[h-1][0], dp[h-1][1]);
        }
        return Math.min(Math.min(dp[n-1][0], dp[n-1][1]),dp[n-1][2]);
        
    }
}