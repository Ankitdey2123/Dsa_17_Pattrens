class Solution {
     private int[] parent;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> p : pairs) {
            int ra = find(p.get(0));
            int rb = find(p.get(1));
            if (ra != rb) {
                parent[ra] = rb;
            }
        }

        // count[root][c] = number of letter c in the group of root
        int[][] count = new int[n][];
        for (int i = 0; i < n; i++) {
            int r = find(i);
            if (count[r] == null) {
                count[r] = new int[26];
            }
            count[r][s.charAt(i) - 'a']++;
        }

        // pointer per group to the smallest letter still available
        int[] ptr = new int[n];

        char[] res = new char[n];
        for (int i = 0; i < n; i++) {
            int r = find(i);
            int[] cnt = count[r];
            while (cnt[ptr[r]] == 0) {
                ptr[r]++;
            }
            res[i] = (char) ('a' + ptr[r]);
            cnt[ptr[r]]--;
        }

        return new String(res);
    }
}