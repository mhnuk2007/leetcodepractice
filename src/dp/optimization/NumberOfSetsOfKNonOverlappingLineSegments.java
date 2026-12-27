package dp.optimization;

// LeetCode 1621 · Number of Sets of K Non-Overlapping Line Segments
public class NumberOfSetsOfKNonOverlappingLineSegments {
    public int numberOfSets(int n, int k) {
        final int MOD = 1_000_000_007;

        long[][] g = new long[n][k + 1];
        long[] prefix = new long[k + 1];

        g[0][0] = 1;
        prefix[0] = g[0][0];

        for (int i = 1; i < n; i++) {
            for (int j = 0; j <= k; j++) {
                long d0 = g[i - 1][j];
                long d1 = (j == 0) ? 0 : prefix[j - 1];
                g[i][j] = (d0 + d1) % MOD;
            }
            for (int j = 0; j <= k; j++) {
                prefix[j] = (prefix[j] + g[i][j]) % MOD;
            }
        }

        return (int) g[n - 1][k];
    }
}
