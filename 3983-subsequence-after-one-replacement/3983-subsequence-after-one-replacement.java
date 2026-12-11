class Solution {
    public boolean canMakeSubsequence(String s, String t) {
                int m = s.length();
        int n = t.length();
        if (m > n) return false;

        // pre[i] = number of chars of t consumed to match s[0..i-1], or n+1 if impossible
        int[] pre = new int[m + 1];
        int p = 0;
        pre[0] = 0;
        for (int i = 0; i < m; i++) {
            while (p < n && t.charAt(p) != s.charAt(i)) {
                p++;
            }
            if (p == n) {
                for (int k = i + 1; k <= m; k++) pre[k] = n + 1;
                break;
            }
            p++;
            pre[i + 1] = p;
        }

        // suf[i] = start index in t of the greedy-from-right match of s[i..m-1], or -1 if impossible
        int[] suf = new int[m + 2];
        suf[m] = n;
        int q = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            while (q >= 0 && t.charAt(q) != s.charAt(i)) {
                q--;
            }
            if (q < 0) {
                for (int k = i; k >= 0; k--) suf[k] = -1;
                break;
            }
            suf[i] = q;
            q--;
        }

        for (int i = 0; i < m; i++) {
            if (pre[i] <= n && suf[i + 1] >= 0 && pre[i] < suf[i + 1]) {
                return true;
            }
        }
        return false;
    }
}