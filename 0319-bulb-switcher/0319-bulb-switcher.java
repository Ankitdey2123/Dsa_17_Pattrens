class Solution {
    public int bulbSwitch(int n) {
                int r = (int) Math.sqrt(n);
        // guard against floating-point rounding
        while ((long) (r + 1) * (r + 1) <= n) r++;
        while ((long) r * r > n) r--;
        return r;
    }
}