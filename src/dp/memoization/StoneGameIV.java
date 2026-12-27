package dp.memoization;

// LeetCode 1510 · Stone Game IV
public class StoneGameIV {
    public boolean winnerSquareGame(int n) {
        Boolean[] dp = new Boolean[n + 1];
        return solve(n, dp);
    }

    private boolean solve(int n, Boolean[] dp) {
        if (n == 0) return false; // no stones left to take -> current player loses
        if (dp[n] != null) return dp[n];

        for (int k = 1; k * k <= n; k++) {
            // if opponent loses after we remove k*k stones, we win
            if (!solve(n - k * k, dp)) {
                return dp[n] = true;
            }
        }

        return dp[n] = false;
    }
}
