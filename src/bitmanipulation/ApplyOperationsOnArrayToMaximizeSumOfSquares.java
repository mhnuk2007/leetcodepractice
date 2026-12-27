package bitmanipulation;

import java.util.List;

// LeetCode 2897 · Apply Operations on Array to Maximize Sum of Squares
public class ApplyOperationsOnArrayToMaximizeSumOfSquares {
    public int maxSum(List<Integer> nums, int k) {
        final int MOD = 1_000_000_007;
        int[] cnt = new int[30];

        for (int x : nums) {
            for (int b = 0; b < 30; b++) {
                cnt[b] += (x >> b) & 1;
            }
        }

        long ans = 0;
        for (int t = 0; t < k; t++) {
            long cur = 0;
            for (int b = 0; b < 30; b++) {
                if (cnt[b] > 0) {
                    cnt[b]--;
                    cur |= 1L << b;
                }
            }
            ans = (ans + cur * cur) % MOD;
        }

        return (int) ans;
    }
}
