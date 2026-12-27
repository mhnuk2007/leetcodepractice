package arrays.matrix;

import java.util.Arrays;

// LeetCode 3963 · Create Grid With Exactly One Path
public class CreateGridWithExactlyOnePath {
    public String[] createGrid(int m, int n) {
        String[] res = new String[m];
        char[] full = new char[n];
        java.util.Arrays.fill(full, '.');
        String top = new String(full);
        char[] row = new char[n];
        java.util.Arrays.fill(row, '#');
        row[n - 1] = '.';
        String other = new String(row);
        for (int i = 0; i < m; i++) {
            res[i] = i == 0 ? top : other;
        }
        return res;
    }
}
