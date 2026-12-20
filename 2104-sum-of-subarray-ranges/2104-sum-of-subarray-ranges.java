class Solution {
    public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMin(nums);
    }

    private long sumMax(int[] a) {
        int n = a.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int[] stack = new int[n];
        int top = 0;

        // previous element >= a[i]
        for (int i = 0; i < n; i++) {
            while (top > 0 && a[stack[top - 1]] < a[i]) top--;
            left[i] = top == 0 ? i + 1 : i - stack[top - 1];
            stack[top++] = i;
        }

        // next element > a[i]
        top = 0;
        for (int i = n - 1; i >= 0; i--) {
            while (top > 0 && a[stack[top - 1]] <= a[i]) top--;
            right[i] = top == 0 ? n - i : stack[top - 1] - i;
            stack[top++] = i;
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (long) a[i] * left[i] * right[i];
        }
        return sum;
    }

    private long sumMin(int[] a) {
        int n = a.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int[] stack = new int[n];
        int top = 0;

        // previous element <= a[i]
        for (int i = 0; i < n; i++) {
            while (top > 0 && a[stack[top - 1]] > a[i]) top--;
            left[i] = top == 0 ? i + 1 : i - stack[top - 1];
            stack[top++] = i;
        }

        // next element < a[i]
        top = 0;
        for (int i = n - 1; i >= 0; i--) {
            while (top > 0 && a[stack[top - 1]] >= a[i]) top--;
            right[i] = top == 0 ? n - i : stack[top - 1] - i;
            stack[top++] = i;
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (long) a[i] * left[i] * right[i];
        }
        return sum;
    }
}