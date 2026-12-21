class Solution {
    private String a, b;
    private int n, m;
    private HashSet<Long> failed = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        a = s1;
        b = s2;
        n = a.length();
        m = b.length();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        long key = ((long) (i * 41 + j)) * 200_000L + (diff + 100_000);
        if (failed.contains(key)) {
            return false;
        }

        // digits in s1: add a number to s1's expanded length
        if (i < n && Character.isDigit(a.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(a.charAt(k)); k++) {
                num = num * 10 + (a.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num)) return true;
            }
        }

        // digits in s2: add a number to s2's expanded length
        if (j < m && Character.isDigit(b.charAt(j))) {
            int num = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(b.charAt(k)); k++) {
                num = num * 10 + (b.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num)) return true;
            }
        }

        // letters
        if (diff == 0) {
            if (i < n && j < m
                    && Character.isLetter(a.charAt(i))
                    && Character.isLetter(b.charAt(j))
                    && a.charAt(i) == b.charAt(j)) {
                if (dfs(i + 1, j + 1, 0)) return true;
            }
        } else if (diff > 0) {
            // s1 is ahead, so a letter of s2 consumes one pending position
            if (j < m && Character.isLetter(b.charAt(j))) {
                if (dfs(i, j + 1, diff - 1)) return true;
            }
        } else {
            // s2 is ahead, so a letter of s1 consumes one pending position
            if (i < n && Character.isLetter(a.charAt(i))) {
                if (dfs(i + 1, j, diff + 1)) return true;
            }
        }

        failed.add(key);
        return false;
    }
}