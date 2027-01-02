class Solution {
    public int longestWPI(int[] hours) {
        int n = hours.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum =0;
        int j=0;
        int ans =0;
        while(j<n){
            if(hours[j]>8){
                sum++;
            }else{
                sum--;
            }
            if(sum>0){
              ans = Math.max(ans, j+1);
            }else{
                if(map.containsKey(sum-1)){
                    ans = Math.max(ans, j-map.get(sum-1));
                }
            }
            map.putIfAbsent(sum, j);
            j++;
        }
        return ans;
    }
}