package dp.memoization;

// LeetCode 1563 · Stone Game V
public class StoneGameV {
    public int stoneGameV(int[] stoneValue) {
        int n = stoneValue.length;
        int[] prefixSum = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefixSum[i + 1] = prefixSum[i] + stoneValue[i];
        }

        Integer[][] dp = new Integer[n][n];
        return solve(stoneValue, 0, n - 1, prefixSum, dp);
    }

    private int solve(int[] stoneValue, int i, int j, int[] prefixSum, Integer[][] dp) {
        // Base case: single pile left, no more splits possible
        if (i == j) return 0;

        // Return memoized result if already computed
        if (dp[i][j] != null) return dp[i][j];

        int best = 0;
        for (int mid = i; mid < j; mid++) {
            int leftSum = prefixSum[mid + 1] - prefixSum[i];
            int rightSum = prefixSum[j + 1] - prefixSum[mid + 1];

            if (leftSum < rightSum) {
                best = Math.max(best, leftSum + solve(stoneValue, i, mid, prefixSum, dp));
            } else if (rightSum < leftSum) {
                best = Math.max(best, rightSum + solve(stoneValue, mid + 1, j, prefixSum, dp));
            } else {
                // Tie: Alice chooses which half to keep.
                // We combine the max check here for a slight micro-optimization.
                best = Math.max(best, leftSum + Math.max(
                    solve(stoneValue, i, mid, prefixSum, dp),
                    solve(stoneValue, mid + 1, j, prefixSum, dp)
                ));
            }
        }

        return dp[i][j] = best;
    }
}
