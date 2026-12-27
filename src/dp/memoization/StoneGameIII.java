package dp.memoization;

// LeetCode 1406 · Stone Game III
public class StoneGameIII {
    public String stoneGameIII(int[] stoneValue) {
        int n = stoneValue.length;
        Integer[] dp = new Integer[n];
        int diff = solve(stoneValue, 0, dp);

        if (diff > 0) return "Alice";
        if (diff < 0) return "Bob";
        return "Tie";

    }
       private int solve(int[] stoneValue, int i, Integer[] dp) {
        int n = stoneValue.length;
        if (i == n) return 0;
        if (dp[i] != null) return dp[i];

        int best = Integer.MIN_VALUE;
        int take = 0;
        for (int x = 1; x <= 3 && i + x <= n; x++) {
            take += stoneValue[i + x - 1];
            best = Math.max(best, take - solve(stoneValue, i + x, dp));
        }

        return dp[i] = best;
    }
}
