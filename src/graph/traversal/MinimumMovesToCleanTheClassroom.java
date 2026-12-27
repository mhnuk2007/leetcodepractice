package graph.traversal;

import java.util.Arrays;
import java.util.Queue;

// LeetCode 3568 · Minimum Moves to Clean the Classroom
public class MinimumMovesToCleanTheClassroom {
    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length;
        int n = classroom[0].length();

        int sr = -1, sc = -1;
        int[][] litterId = new int[m][n];
        for (int[] row : litterId) {
            Arrays.fill(row, -1);
        }

        int numLitter = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char c = classroom[i].charAt(j);
                if (c == 'S') {
                    sr = i;
                    sc = j;
                } else if (c == 'L') {
                    litterId[i][j] = numLitter++;
                }
            }
        }

        if (numLitter == 0) return 0;
        int targetMask = (1 << numLitter) - 1;

        // Initial state mask
        int initMask = (litterId[sr][sc] != -1) ? (1 << litterId[sr][sc]) : 0;
        if (initMask == targetMask) return 0;

        // maxEnergy[r][c][mask] tracks the max energy we had upon reaching this state.
        // Dimension: 20 * 20 * 1024 = 409,600 ints (~1.6 MB)
        int[][][] maxEnergy = new int[m][n][1 << numLitter];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                Arrays.fill(maxEnergy[i][j], -1);
            }
        }

        maxEnergy[sr][sc][initMask] = energy;

        // Custom 1D Queue tracking (r, c, mask, energy) packed into a single 32-bit int
        // Layout: r (5 bits) | c (5 bits) | mask (10 bits) | energy (6 bits)
        int[] queue = new int[1000000]; // Start with 1M (~4 MB), scales dynamically if needed
        int qHead = 0, qTail = 0;

        queue[qTail++] = (sr << 21) | (sc << 16) | (initMask << 6) | energy;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        int moves = 0;

        while (qHead < qTail) {
            int levelSize = qTail - qHead;

            // Level-by-level BFS loop completely eliminates the need for a dist[] array
            for (int i = 0; i < levelSize; i++) {
                int state = queue[qHead++];

                int e = state & 0x3F;
                int mask = (state >> 6) & 0x3FF;
                int c = (state >> 16) & 0x1F;
                int r = (state >> 21) & 0x1F;

                // If we've already found a better path to this exact state, prune this branch
                if (maxEnergy[r][c][mask] > e) continue;
                if (e == 0) continue;

                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];

                    if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;

                    char cell = classroom[nr].charAt(nc);
                    if (cell == 'X') continue;

                    int ne = e - 1;
                    int nmask = mask;

                    if (cell == 'R') {
                        ne = energy;
                    } else if (cell == 'L') {
                        nmask |= (1 << litterId[nr][nc]);
                    }

                    if (nmask == targetMask) return moves + 1;

                    // Only add to the queue if it strictly improves our energy reserves for this state
                    if (ne > maxEnergy[nr][nc][nmask]) {
                        maxEnergy[nr][nc][nmask] = ne;

                        // Dynamic resizing safeguard for the custom array queue
                        if (qTail == queue.length) {
                            int[] newQueue = new int[queue.length * 2];
                            System.arraycopy(queue, qHead, newQueue, 0, qTail - qHead);
                            qTail -= qHead;
                            qHead = 0;
                            queue = newQueue;
                        }

                        queue[qTail++] = (nr << 21) | (nc << 16) | (nmask << 6) | ne;
                    }
                }
            }
            moves++;
        }

        return -1;
    }
}
