package arrays.greedy;

import java.util.Arrays;

// LeetCode 3727 · Maximum Alternating Sum of Squares
public class MaximumAlternatingSumOfSquares {
    public long maxAlternatingSum(int[] nums) {
        int n = nums.length;
        long[] sq = new long[n];

        for (int i = 0; i < n; i++) {
            sq[i] = (long) nums[i] * nums[i];
        }

        Arrays.sort(sq);

        long result = 0;
        int minusCount = n / 2;

        for (int i = 0; i < n; i++) {
            if (i < minusCount) result -= sq[i];
            else result += sq[i];
        }

        return result;
    }
}
