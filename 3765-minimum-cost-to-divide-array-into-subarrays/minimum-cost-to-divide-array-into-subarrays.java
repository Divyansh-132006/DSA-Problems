class Solution {
    long fxn(int i , int[]nums, int k, long[]prenum, long[]precost, long[] dp){
        int n = nums.length;
        if(i ==n) return 0;
        if(dp[i] != -1) return dp[i];
        long ans = Long.MAX_VALUE;
        for(int j =i; j<n; j++){
            long sum = prenum[j+1];
            long cost = precost[j+1]-precost[i];
            long rem = precost[n]-precost[i];
            long currcost = sum * cost + (long) k*rem;
            currcost += fxn(j+1, nums,k,prenum,precost, dp);
            ans = Math.min(ans, currcost);
        }
        return dp[i] = ans;
    }
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] dp = new long[n+1];
        Arrays.fill(dp, -1);

        long[] prenum = new long[n+1];
        long[] precost = new long[n+1];

        for(int i =0; i<n; i++){
            prenum[i+1] = prenum[i] + nums[i];
            precost[i+1] = precost[i] + cost[i];
        }

        return fxn(0, nums, k, prenum , precost, dp);
    }
}