class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int i = 0;
        int j = 0;
        int ans = 0;
       while(j<n){
        sum += nums[j];
        if(map.containsKey(sum-k)){
            ans += map.get(sum-k);
        }
         map.put(sum, map.getOrDefault(sum, 0) + 1);
        j++;
       }
        return ans;
    }
}