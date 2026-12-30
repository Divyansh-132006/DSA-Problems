class Solution {
    public long countSubarrays(int[] nums, long k) {
        int n = nums.length;
        long pro = 0;
        int i =0, j=0;
        long count =0;
        while(j<n){
            pro += nums[j];
           
            while(pro * (j-i+1) >= k){
                pro -= nums[i];
                i++;
            }
            count += j-i+1;
            j++;
    
        }
        return count;
    }

}