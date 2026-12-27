package segmenttree;

import java.util.Arrays;

// LeetCode 2916 · Subarrays Distinct Element Sum of Squares II
public class SubarraysDistinctElementSumOfSquaresII {
    static final long MOD = 1_000_000_007L;
    long[] sum, sq, lazy;

    public int sumCounts(int[] nums) {
        int n = nums.length;
        sum = new long[4 * n];
        sq = new long[4 * n];
        lazy = new long[4 * n];

        int[] last = new int[100001];
        Arrays.fill(last, -1);

        long ans = 0;
        for (int j = 0; j < n; j++) {
            int p = last[nums[j]];
            update(1, 0, n - 1, p + 1, j, 1);
            last[nums[j]] = j;
            ans = (ans + sq[1]) % MOD;
        }
        return (int) ans;
    }

    private void apply(int node, int len, long v) {
        sq[node] = (sq[node] + 2 * v % MOD * sum[node] + (long) len * v % MOD * v) % MOD;
        sum[node] = (sum[node] + v * len) % MOD;
        lazy[node] = (lazy[node] + v) % MOD;
    }

    private void push(int node, int lo, int hi) {
        if (lazy[node] != 0) {
            int mid = (lo + hi) >>> 1;
            apply(node * 2, mid - lo + 1, lazy[node]);
            apply(node * 2 + 1, hi - mid, lazy[node]);
            lazy[node] = 0;
        }
    }

    private void update(int node, int lo, int hi, int l, int r, long v) {
        if (l > hi || r < lo) return;
        if (l <= lo && hi <= r) {
            apply(node, hi - lo + 1, v);
            return;
        }
        push(node, lo, hi);
        int mid = (lo + hi) >>> 1;
        update(node * 2, lo, mid, l, r, v);
        update(node * 2 + 1, mid + 1, hi, l, r, v);
        sum[node] = (sum[node * 2] + sum[node * 2 + 1]) % MOD;
        sq[node] = (sq[node * 2] + sq[node * 2 + 1]) % MOD;
    }
}
