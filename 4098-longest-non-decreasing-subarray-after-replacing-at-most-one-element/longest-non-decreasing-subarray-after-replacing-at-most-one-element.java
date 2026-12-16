class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int [] left = new int[n];
        int right[] = new int[n];
        Arrays.fill(right, 1);
        Arrays.fill(left, 1);

        int maxleft =1;
        for(int i =1; i<n;i++){
            if(nums[i]>= nums[i-1]){
                left[i] = left[i-1] +1;
                maxleft = Math.max(maxleft, left[i]);
            }
        }
        for(int i=n-2; i>= 0; i--){
           if (nums[i] <= nums[i + 1]) right[i] = right[i + 1] + 1;
        }
        int ans = Math.min(maxleft + 1, n);
        for (int i = 1; i <= n - 2; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
            }
        }
        return ans;
    }
}