class Solution {
    public long maxProduct(int[] nums) {
                int n = nums.length;
        int[] a = nums.clone();
        Arrays.sort(a);

        // candidate indices: two smallest and two largest (deduplicated)
        int[] idx = {0, 1, n - 2, n - 1};
        long V = 100_000L;
        long best = Long.MIN_VALUE;

        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 4; j++) {
                if (idx[i] == idx[j]) continue;
                long prod = (long) a[idx[i]] * a[idx[j]];
                best = Math.max(best, prod * V);
                best = Math.max(best, prod * -V);
            }
        }

        return best;
    }
}