package dp.grid;

// LeetCode 2267 ·  Check if There Is a Valid Parentheses String Path
public class CheckIfThereIsAValidParenthesesStringPath {
    public boolean hasValidPath(char[][] grid) {
        int m = grid.length, n = grid[0].length;

        if ((m + n - 1) % 2 != 0) return false;
        if (grid[0][0] == ')' || grid[m - 1][n - 1] == '(') return false;

        int maxBalance = m + n;
        boolean[][] dp = new boolean[n][maxBalance + 1];

        for (int i = 0; i < m; i++) {
            boolean[][] newDp = new boolean[n][maxBalance + 1];
            for (int j = 0; j < n; j++) {
                int delta = (grid[i][j] == '(') ? 1 : -1;

                if (i == 0 && j == 0) {
                    if (delta == 1) newDp[0][1] = true;
                    continue;
                }

                boolean[] fromTop = (i > 0) ? dp[j] : null;
                boolean[] fromLeft = (j > 0) ? newDp[j - 1] : null;

                for (int b = 0; b <= maxBalance; b++) {
                    boolean reachable = (fromTop != null && fromTop[b]) ||
                                         (fromLeft != null && fromLeft[b]);
                    if (reachable && b + delta >= 0 && b + delta <= maxBalance) {
                        newDp[j][b + delta] = true;
                    }
                }
            }
            dp = newDp;
        }

        return dp[n - 1][0];
    }
}
