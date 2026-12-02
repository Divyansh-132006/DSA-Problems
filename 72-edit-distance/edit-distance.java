class Solution {
    int fxn(String word1, String word2, int i , int j , int[][]dp){
          int  n = word1.length();
        int  m = word2.length();
          if(i < 0) return j + 1;
          if(j < 0) return i + 1;
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        if(word1.charAt(i) == word2.charAt(j)){
           return dp[i][j] =  fxn(word1, word2, i-1, j-1, dp);
        }
            int insert = fxn(word1, word2, i,j-1, dp);
            int del = fxn(word1, word2, i-1, j, dp);
            int replce = fxn(word1, word2, i-1, j-1, dp);
            return dp[i][j] =1+ Math.min(insert, Math.min(del, replce));
        
    }   
 public int minDistance(String word1, String word2) {
        int  n = word1.length();
        int  m = word2.length();
        int dp[][] = new int[n+1][m+1];
        for(int i =0; i<n+1;i++){
            Arrays.fill(dp[i], -1);
        }
        return fxn(word1, word2, n-1, m-1, dp);
    }
}