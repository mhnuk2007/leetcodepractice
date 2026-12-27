package dp.linear;

// LeetCode 3524 · Find X Value of Array I
public class FindXValueOfArrayI {
    public long[] resultArray(int[] nums, int k) {
        int n = nums.length;
        long[] result = new long[k];
        long[] dp = new long[k];

        for (int i = 0; i < n; i++) {
            long[] newDp = new long[k];
            int val = nums[i] % k;

            newDp[val] += 1;

            for (int r = 0; r < k; r++) {
                if (dp[r] > 0) {
                    int newR = (r * val) % k;
                    newDp[newR] += dp[r];
                }
            }

            dp = newDp;
            for (int r = 0; r < k; r++) {
                result[r] += dp[r];
            }
        }

        return result;
    }
}
