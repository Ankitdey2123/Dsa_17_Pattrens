class Solution {
    public int minDeletion(String s, int k) {
         int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        Arrays.sort(freq); // ascending

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) distinct++;
        }

        int removeCount = Math.max(0, distinct - k);
        int deletions = 0;
        int removed = 0;

        // zeros come first after sorting, so skip them
        for (int i = 0; i < 26 && removed < removeCount; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                removed++;
            }
        }

        return deletions;   
    }
}