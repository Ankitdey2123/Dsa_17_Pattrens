class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
                int n = items.length;

        // cnt[f] = number of items with factor f; mult[f] = items whose factor is a multiple of f
        int[] cnt = new int[n + 1];
        for (int[] it : items) cnt[it[0]]++;
        int[] mult = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            for (int g = f; g <= n; g += f) {
                mult[f] += cnt[g];
            }
        }

        long minPrice = Long.MAX_VALUE;
        long[] order = new long[n];
        for (int i = 0; i < n; i++) {
            minPrice = Math.min(minPrice, items[i][1]);
            order[i] = ((long) items[i][1] << 20) | i; // n <= 1e5 < 2^20
        }
        Arrays.sort(order);

        long R = budget;
        long d = 0;
        long best = R / minPrice;

        for (int k = 0; k < n; k++) {
            int idx = (int) (order[k] & ((1 << 20) - 1));
            long p = items[idx][1];
            long c = mult[items[idx][0]] - 1;
            if (c == 0) continue;

            long t = Math.min(c, R / p);
            if (t > 0) {
                long cand = 2 * (d + t) + (R - t * p) / minPrice;
                best = Math.max(best, cand);
            }
            if (t < c) break;
            R -= t * p;
            d += t;
        }

        return (int) best;
    }
}