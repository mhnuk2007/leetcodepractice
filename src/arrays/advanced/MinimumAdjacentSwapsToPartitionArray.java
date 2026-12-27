package arrays.advanced;

// LeetCode 3994 · Minimum Adjacent Swaps to Partition Array
public class MinimumAdjacentSwapsToPartitionArray {
    public int minAdjacentSwaps(int[] nums, int a, int b) {
        final int MOD = 1_000_000_007;
        int m = 0, r = 0, ans = 0;
        for(int i = 0; i < nums.length; i++){
            if (nums[i] < a) ans += m + r;
            else if (nums[i] <= b) {
                ans += r;
                m++;
            }
            else r++;
            ans%=MOD;
        }
        return ans;
    }
}
