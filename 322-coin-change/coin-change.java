class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int [][] dp = new int[n+1][amount+1];
        int maxxx = 1000000000;
        for(int i =0; i<=n;i++){
            Arrays.fill(dp[i], maxxx);
            dp[i][0] =0;
        }
        for(int i =1 ;i<=n ;i++){
            for(int j =1; j<=amount; j++){
                int skip = dp[i-1][j];
                int take=maxxx;
                if(j >= coins[i-1]){
                    take  = 1+ dp[i][j-coins[i-1]];
                }
                dp[i][j] = Math.min(take, skip);
            }            
        }
        if(dp[n][amount] == maxxx){
            return -1;
        }
        return dp[n][amount];
    }
}