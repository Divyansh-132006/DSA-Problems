// class Solution {
//     int fxn(int[] nums, int i, int j) {
//         int n = nums.length;
//         int zeroct = 0;
//         int onect = 0;
//         int max = 0;
//         if (j >= n) return 0;
//         for (int k = i; k <= j; k++) {
//             if (nums[k] == 0) {
//                 zeroct++;
//             } else {
//                 onect++;
//             }
//         }
//         if (zeroct == onect) {
//             max = j - i + 1;
//         }
//         return Math.max(max, fxn(nums, i, j + 1));
//     }

//     public int findMaxLength(int[] nums) {
//         int max = 0;
//         for (int i = 0; i < nums.length; i++) {
//             max = Math.max(max, fxn(nums, i, i));
//         }
//         return max;
//     }
// }

class Solution{
    public int findMaxLength(int[] nums){
    int n= nums.length;
    HashMap<Integer, Integer> map = new HashMap<>();
    map.put(0, -1);
   int j =0;
   int sum =0;
   int ans =0;
   while(j<n){
    if(nums[j] == 0){
        sum--;
    }else{
        sum++;
    }
          if(map.containsKey(sum)){
            ans = Math.max(ans, j-map.get(sum));
          }else{
            map.put(sum ,j);
          }
          j++;
   }
   return ans;
    }
}