class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int total = count(grid, m, n);

        // flip vertically for inverse pyramids
        int[][] flipped = new int[m][];
        for (int i = 0; i < m; i++) {
            flipped[i] = grid[m - 1 - i];
        }
        total += count(flipped, m, n);

        return total;
    }

    private int count(int[][] g, int m, int n) {
        int[][] dp = new int[m][n];
        int res = 0;

        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 0) {
                    dp[i][j] = 0;
                } else if (i == m - 1 || j == 0 || j == n - 1) {
                    dp[i][j] = 1;
                } else {
                    dp[i][j] = 1 + Math.min(dp[i + 1][j - 1],
                                   Math.min(dp[i + 1][j], dp[i + 1][j + 1]));
                }
                if (dp[i][j] > 1) {
                    res += dp[i][j] - 1;
                }
            }
        }

        return res;
    }
}