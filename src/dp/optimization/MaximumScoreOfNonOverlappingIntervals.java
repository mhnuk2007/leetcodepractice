package dp.optimization;

import java.util.Arrays;
import java.util.List;

// LeetCode 3414 · Maximum Score of Non-overlapping Intervals
public class MaximumScoreOfNonOverlappingIntervals {
    public int[] maximumWeight(List<List<Integer>> intervals) {
        int n = intervals.size();

        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> intervals.get(a).get(1) - intervals.get(b).get(1));

        int[] left = new int[n];
        int[] right = new int[n];
        int[] weight = new int[n];
        int[] origIndex = new int[n];
        for (int i = 0; i < n; i++) {
            List<Integer> iv = intervals.get(order[i]);
            left[i] = iv.get(0);
            right[i] = iv.get(1);
            weight[i] = iv.get(2);
            origIndex[i] = order[i];
        }

        int[] prevCount = new int[n];
        for (int i = 0; i < n; i++) {
            prevCount[i] = upperBoundLess(right, i, left[i]);
        }

        long[][] dpScore = new long[n + 1][5];
        int[][][] dpIdx = new int[n + 1][5][4];
        int[][] dpCount = new int[n + 1][5];

        for (int k = 0; k <= 4; k++) {
            Arrays.fill(dpIdx[0][k], -1);
        }

        for (int i = 1; i <= n; i++) {
            int idx = i - 1;
            int prevDpIdx = prevCount[idx];

            for (int k = 0; k <= 4; k++) {
                long bestScore = dpScore[i - 1][k];
                int[] bestIdxArr = dpIdx[i - 1][k];
                int bestCount = dpCount[i - 1][k];

                if (k >= 1) {
                    long candScore = dpScore[prevDpIdx][k - 1] + weight[idx];
                    int[] prevArr = dpIdx[prevDpIdx][k - 1];
                    int prevCnt = dpCount[prevDpIdx][k - 1];

                    int[] candArr = new int[]{-1, -1, -1, -1};
                    int insertPos = 0;
                    while (insertPos < prevCnt && prevArr[insertPos] < origIndex[idx]) {
                        candArr[insertPos] = prevArr[insertPos];
                        insertPos++;
                    }
                    candArr[insertPos] = origIndex[idx];
                    for (int p = insertPos; p < prevCnt; p++) {
                        candArr[p + 1] = prevArr[p];
                    }
                    int candCount = prevCnt + 1;

                    if (isBetter(candScore, candArr, candCount, bestScore, bestIdxArr, bestCount)) {
                        bestScore = candScore;
                        bestIdxArr = candArr;
                        bestCount = candCount;
                    }
                }

                dpScore[i][k] = bestScore;
                dpIdx[i][k] = bestIdxArr;
                dpCount[i][k] = bestCount;
            }
        }

        long bestScore = dpScore[n][0];
        int[] bestArr = dpIdx[n][0];
        int bestCount = dpCount[n][0];
        for (int k = 1; k <= 4; k++) {
            if (isBetter(dpScore[n][k], dpIdx[n][k], dpCount[n][k], bestScore, bestArr, bestCount)) {
                bestScore = dpScore[n][k];
                bestArr = dpIdx[n][k];
                bestCount = dpCount[n][k];
            }
        }

        int[] result = new int[bestCount];
        System.arraycopy(bestArr, 0, result, 0, bestCount);
        return result;
    }

    private boolean isBetter(long score1, int[] arr1, int count1, long score2, int[] arr2, int count2) {
        if (score1 != score2) return score1 > score2;
        int minLen = Math.min(count1, count2);
        for (int p = 0; p < minLen; p++) {
            if (arr1[p] != arr2[p]) return arr1[p] < arr2[p];
        }
        return count1 < count2;
    }

    private int upperBoundLess(int[] right, int i, int target) {
        int lo = 0, hi = i;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (right[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
