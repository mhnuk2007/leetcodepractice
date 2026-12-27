package arrays.greedy;

// LeetCode 2333 · Minimum Sum of Squared Difference
public class MinimumSumOfSquaredDifference {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int n = nums1.length;
        int max = 0;
        int[] diff = new int[n];

        for (int i = 0; i < n; i++) {
            diff[i] = Math.abs(nums1[i] - nums2[i]);
            max = Math.max(max, diff[i]);
        }

        long[] cnt = new long[max + 1];
        for (int d : diff) cnt[d]++;

        long k = (long) k1 + k2;

        for (int d = max; d > 0 && k > 0; d--) {
            if (cnt[d] == 0) continue;
            long move = Math.min(cnt[d], k);
            cnt[d] -= move;
            cnt[d - 1] += move;
            k -= move;
        }

        long result = 0;
        for (int d = 1; d <= max; d++) {
            result += cnt[d] * d * d;
        }

        return result;
    }
}
