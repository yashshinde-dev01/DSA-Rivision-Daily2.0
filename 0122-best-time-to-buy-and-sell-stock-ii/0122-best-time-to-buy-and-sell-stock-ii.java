class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(prices, 0, 1, dp);
    }

    public int solve(int[] prices, int idx, int buy, int[][] dp) {

        if (idx == prices.length) {
            return 0;
        }

        if (dp[idx][buy] != -1) {
            return dp[idx][buy];
        }

        int profit;

        if (buy == 1) {
            int take = -prices[idx] + solve(prices, idx + 1, 0, dp);
            int skip = solve(prices, idx + 1, 1, dp);

            profit = Math.max(take, skip);

        } else {
            int sell = prices[idx] + solve(prices, idx + 1, 1, dp);
            int skip = solve(prices, idx + 1, 0, dp);

            profit = Math.max(sell, skip);
        }

        return dp[idx][buy] = profit;
    }
}