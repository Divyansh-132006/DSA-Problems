// // class Solution {
// //     int dp[][];
// //     int fxn(String text1, String text2, int i, int j) {
// //         if (i < 0 || j < 0) return 0;
// //         if (dp[i][j] != -1) return dp[i][j];
// //         if (text1.charAt(i) == text2.charAt(j)) {
// //             return dp[i][j] = 1 + fxn(text1, text2, i - 1, j - 1);
// //         } else {
// //             return dp[i][j] = Math.max(
// //                 fxn(text1, text2, i - 1, j),
// //                 fxn(text1, text2, i, j - 1)
// //             );
// //         }
// //     }
// //     public int longestCommonSubsequence(String text1, String text2) {
// //         dp = new int[text1.length()][text2.length()];
// //         for (int i = 0; i < text1.length(); i++) {
// //             Arrays.fill(dp[i], -1);
// //         }
// //         return fxn(text1, text2, text1.length() - 1, text2.length() - 1);
// //     }
// // }

// // class Solution{
// //     public int longestCommonSubsequence(String text1, String text2){
// //         int dp[][] = new int[text1.length()+1][text2.length()+1];
// //         for(int i=0; i<text1.length(); i++){
// //             dp[i][0] = 0;
// //         }
// //         for(int j=0; j<text2.length(); j++){
// //             dp[0][j] = 0;
// //         }
// //         for(int i=1; i<text1.length()+1; i++){
// //            for(int j=1; j<text2.length()+1; j++){
// //             if(text1.charAt(i-1) == text2.charAt(j-1)){
// //                 dp[i][j] =  1+dp[i-1][j-1];
// //             }else{
// //                 dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
// //             }

// //            }
// //         }
// //         return dp[text1.length()][text2.length()];
// //     }
// // } 


// class Solution{
//     public int longestCommonSubsequence(String text1, String text2){
//           int n = text1.length();
//           int m = text2.length();
//           int dp[][] = new int[n+1][m+1];
//           for(int i =0; i<n;i++){
//             dp[i][0] = 0; // kyuki ekkk bhi string empty hui phir hone wla nahi hai
//           }
//           for(int j=0; j<text2.length(); j++){
//             dp[0][j] = 0;
//         }
//           for(int i =1; i<n+1; i++){
//             for(int j=1; j<m+1;j++){
//                 if(text1.charAt(i-1) == text2.charAt(j-1)){
//                     dp[i][j] = 1 + dp[i-1][j-1];
//                 }else{
//                     dp[i][j] = Math.max(dp[i][j-1], dp[i-1][j]);
//                 }
//             }
//           }
//           return dp[n][m];
//     }
// }    


class Solution{
    public int longestCommonSubsequence(String text1, String text2){
        int n = text1.length();
        int m = text2.length();
        int [][] dp = new int[n+1][m+1];
        for(int i =1; i<n+1;i++){
           for(int j =1; j<m+1;j++){
            if(text1.charAt(i-1) == text2.charAt(j-1)){
                 dp[i][j] = dp[i-1][j-1] +1;
            }else{
                 dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
            }
           }
        }
        return dp[n][m];
    }
}