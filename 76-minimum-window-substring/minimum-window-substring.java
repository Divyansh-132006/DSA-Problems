class Solution {
    public String minWindow(String s, String t) {
        int n = s.length();
        int count = t.length();
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < count; i++) {
            map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0) + 1);
        }
        int i = 0, j = 0;
        int ans =Integer.MAX_VALUE;
        int start =0;
        while (j < n) {
            if (map.getOrDefault(s.charAt(j), 0) > 0) {
                count--;
            }
                map.put(s.charAt(j), map.getOrDefault(s.charAt(j), 0) - 1);
                j++;
            while(count == 0) {
                if(j-i < ans){
                    ans = j-i;
                    start =i;
                }
                map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)  +1);
                if (map.getOrDefault(s.charAt(i), 0) > 0) {
                    count++;
                }
                i++;
            }
        }

        return ans == Integer.MAX_VALUE ? "" : s.substring(start, start+ans);
    }
}