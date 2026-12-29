class Solution {
    public int balancedString(String s) {
        int n = s.length();
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        int tar = n/4;
        int i =0, j=0; 
        int ans  = Integer.MAX_VALUE;
        if(map.getOrDefault('Q', 0) == tar && map.getOrDefault('R', 0) == tar && map.getOrDefault('E', 0) == tar && map.getOrDefault('W', 0) == tar){
            return 0;
        }
        while(j<n){
            map.put(s.charAt(j), map.getOrDefault(s.charAt(j), 0)-1);
            j++;
            while(map.getOrDefault('Q', 0) <= tar && map.getOrDefault('R', 0) <= tar && map.getOrDefault('E', 0) <= tar && map.getOrDefault('W', 0) <= tar){
                ans = Math.min(ans, j-i);
                map.put(s.charAt(i), map.get(s.charAt(i)) + 1);
                i++;
            }
        }
        return ans;
    }
}