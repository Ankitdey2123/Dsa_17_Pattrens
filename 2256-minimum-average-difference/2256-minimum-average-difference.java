class Solution {
    public int minimumAverageDifference(int[] nums) {
                int n = nums.length;

        long total = 0;
        for (int x : nums) {
            total += x;
        }

        long prefix = 0;
        long best = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            prefix += nums[i];

            long leftAvg = prefix / (i + 1);
            int rightCount = n - i - 1;
            long rightAvg = rightCount == 0 ? 0 : (total - prefix) / rightCount;

            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < best) {
                best = diff;
                ans = i;
            }
        }

        return ans;
    }
}