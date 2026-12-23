class Solution {
    // int prefix(int[] cardPoints, int k, int i){
    //     if(i == k) return 0;
    //     int sum = cardPoints[i] + prefix(cardPoints, k, i+1);
    //     return sum;
    // }
    // int sufix(int[] cardPoints, int k, int i){
    //     if(k == 0) return 0;
    //     int sum = cardPoints[i] + sufix(cardPoints, k-1, i-1);
    //     return sum;
    // }
    // public int maxScore(int[] cardPoints, int k) {
    //     int n = cardPoints.length;
    //     int totalsum = Integer.MIN_VALUE;
    //     for(int i =0; i<=k; i++){
    //         int left = prefix(cardPoints,i, 0);
    //         int right = sufix(cardPoints, k-i,n-1);
    //         totalsum = Math.max(totalsum, left+right);
    //     }
    //     return totalsum;
    // }
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int prefix =0;
        int sufix =0;
        for(int i =0; i<k;i++){
            prefix += cardPoints[i];
        }
        int totalsum = prefix;
        for(int i =0; i<k;i++){
            prefix -= cardPoints[k-1-i];
            sufix += cardPoints[n-1-i];
          totalsum = Math.max(totalsum, prefix+sufix);
        }
        return totalsum;
    }
}