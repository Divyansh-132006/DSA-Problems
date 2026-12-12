class Solution {
    public long maxProduct(int[] nums) {
        long max =0;
        long smax =0;
        for(int i =0; i<nums.length;i++){
            nums[i] = Math.abs(nums[i]);
            if(nums[i]>max){
                smax = max;
                max = nums[i];
            }else if(nums[i] > smax){
                smax = nums[i];
            }
        }
        return max*smax * 100000;
    }
}