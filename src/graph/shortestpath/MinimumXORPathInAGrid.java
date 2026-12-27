package graph.shortestpath;

import java.util.Arrays;

// LeetCode 3882 · Minimum XOR Path in a Grid
public class MinimumXORPathInAGrid {
    public int minCost(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        boolean[][] prev = new boolean[n][1024];
        boolean[][] cur = new boolean[n][1024];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                boolean[] c = cur[j];
                java.util.Arrays.fill(c, false);
                int v = grid[i][j];
                if (i == 0 && j == 0) {
                    c[v] = true;
                    continue;
                }
                if (i > 0) {
                    boolean[] p = prev[j];
                    for (int x = 0; x < 1024; x++) if (p[x]) c[x ^ v] = true;
                }
                if (j > 0) {
                    boolean[] l = cur[j - 1];
                    for (int x = 0; x < 1024; x++) if (l[x]) c[x ^ v] = true;
                }
            }
            boolean[][] t = prev;
            prev = cur;
            cur = t;
        }
        for (int x = 0; x < 1024; x++) if (prev[n - 1][x]) return x;
        return -1;
    }
}
