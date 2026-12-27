package arrays.rotation;

// LeetCode 3942 · Minimum Operations to Sort a Permutation
public class MinimumOperationsToSortAPermutation {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int k = nums[0];
        boolean inc = true, dec = true;
        for (int i = 1; i < n && (inc || dec); i++) {
            int p = nums[i - 1], c = nums[i];
            if (c != (p + 1 == n ? 0 : p + 1)) inc = false;
            if (c != (p == 0 ? n - 1 : p - 1)) dec = false;
        }
        if (inc && k == 0) return 0;
        if (inc || dec) return Math.min(n - k, k + 2);
        return -1;
    }
}
