class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int result = Integer.MAX_VALUE;
        HashSet<Integer> hash = new HashSet<>();
        for (int num : nums) {
            hash.add(num);
        }
        ArrayList<Integer> temp = new ArrayList<>(hash);
        Collections.sort(temp);
        for (int i = 0; i < temp.size(); i++) {
            int L = temp.get(i);
            int R = L + n - 1;
            int j = upperBound(temp, R);
            int range = j - i;
            int count = n-range;
            result = Math.min(result, count);
        }

        return result;
    }
     int upperBound(ArrayList<Integer> temp, int target) {
        int low = 0;
        int high = temp.size();

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (temp.get(mid) <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}