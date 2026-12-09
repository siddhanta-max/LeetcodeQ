class Solution {
    public int coinChange(int[] coins, int amount) {
        
        int n = coins.length;

        int[][] dp = new int[n+1][amount+1];

        dp[0][0] = 0;
        int INF = amount + 1;

        for(int i = 0; i <= amount; i++)
        {
            dp[0][i] = INF;
        }

        for(int i = 1; i <= n; i++)
        {
            for(int j = 1; j <= amount; j++)
            {
                if (coins[i-1] > j)
                {
                    dp[i][j] = dp[i-1][j];
                }
                else
                {
                    int take = 1 + dp[i][j-coins[i-1]];
                    int skip = dp[i-1][j];
                    dp[i][j] = Math.min(take,skip);
                }
            }
        }
        return dp[n][amount] == INF ? -1 : dp[n][amount];
    }
}