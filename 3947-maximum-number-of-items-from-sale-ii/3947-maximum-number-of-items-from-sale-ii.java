class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxF = 0, minP = Integer.MAX_VALUE;

        for (int[] x : items) {
            maxF = Math.max(maxF, x[0]);
            minP = Math.min(minP, x[1]);
        }

        int[] freq = new int[maxF + 1];

        for (int[] x : items) {
            freq[x[0]]++;
        }

        int[] gain = new int[maxF + 1];

        for (int i = 1; i <= maxF; i++) {
            for (int j = i; j <= maxF; j += i) {
                gain[i] += freq[j];
            }
            gain[i]--;
        }

        items = java.util.Arrays.copyOf(items, n);
        java.util.Arrays.sort(items, (a, b) -> a[1] - b[1]);

        long ans = 0;
        long rem = budget;

        for (int[] x : items) {
            int f = x[0], p = x[1];

            if (p >= 2L * minP)
                break;

            int cnt = gain[f];
            if (cnt <= 0)
                continue;

            long take = Math.min(cnt, rem / p);
            ans += take * 2;
            rem -= take * p;
        }

        ans += rem / minP;

        return (int) ans;
    }
}