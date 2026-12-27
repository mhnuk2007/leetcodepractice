package dp.grid;

import java.util.Arrays;
import java.util.List;

// LeetCode 1301 · Number of Paths with Max Score
public class NumberOfPathsWithMaxScore {
    public int[] pathsWithMaxScore(List<String> board) {
        int n = board.size();
        final int MOD = 1_000_000_007;

        long[][] dp = new long[n][n];
        long[][] cnt = new long[n][n];

        for (long[] row : dp) Arrays.fill(row, -1);

        dp[n - 1][n - 1] = 0;
        cnt[n - 1][n - 1] = 1;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                char c = board.get(i).charAt(j);
                if (c == 'X') continue;
                if (i == n - 1 && j == n - 1) continue;

                long bestSum = -1;
                long ways = 0;

                int[][] preds = {{i + 1, j}, {i, j + 1}, {i + 1, j + 1}};
                for (int[] p : preds) {
                    int pi = p[0], pj = p[1];
                    if (pi >= n || pj >= n) continue;
                    if (dp[pi][pj] == -1) continue;

                    if (dp[pi][pj] > bestSum) {
                        bestSum = dp[pi][pj];
                        ways = cnt[pi][pj];
                    } else if (dp[pi][pj] == bestSum) {
                        ways = (ways + cnt[pi][pj]) % MOD;
                    }
                }

                if (bestSum == -1) continue;

                int value = (c == 'E') ? 0 : (c - '0');
                dp[i][j] = bestSum + value;
                cnt[i][j] = ways;
            }
        }

        if (dp[0][0] == -1) {
            return new int[]{0, 0};
        }

        return new int[]{(int) dp[0][0], (int) cnt[0][0]};
    }
}
