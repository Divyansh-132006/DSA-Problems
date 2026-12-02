class Solution {
    public int findLengthOfLCIS(int[] arr) {
        int n = arr.length;
        if (n == 0) return 0;
        int count = 1;
        int maxcount = 1;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] < arr[i + 1]) {
                count++;
            } else {
                count = 1;
            }
            maxcount = Math.max(maxcount, count);
        }
        return maxcount;
    }
}
