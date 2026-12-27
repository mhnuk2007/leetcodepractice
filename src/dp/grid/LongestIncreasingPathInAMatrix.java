package dp.grid;

import java.util.Arrays;

// LeetCode 329 · Longest Increasing Path in a Matrix
public class LongestIncreasingPathInAMatrix {
    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        for (int[] row : dp){
            Arrays.fill(row, -1);
        }

        int ans = 0;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
               ans = Math.max(ans, dfs(matrix, i, j, -1, dp));
            }
        }
        return ans;
    }

    private int dfs(int[][] matrix, int i, int j, int parent, int[][] dp){
        if(i < 0 || i >= matrix.length || j < 0 || j >= matrix[0].length || matrix[i][j] <= parent) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        int up = dfs(matrix, i - 1, j, matrix[i][j], dp);
        int down = dfs(matrix, i + 1, j, matrix[i][j], dp);
        int left = dfs(matrix, i, j - 1, matrix[i][j], dp);
        int right = dfs(matrix, i, j + 1, matrix[i][j], dp);
        dp[i][j] = 1 + Math.max(Math.max(up, down), Math.max(left, right));
        return dp[i][j];
    }
}
