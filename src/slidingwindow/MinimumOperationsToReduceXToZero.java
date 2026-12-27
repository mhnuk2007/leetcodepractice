package slidingwindow;

// LeetCode 1658 · Minimum Operations to Reduce X to Zero
public class MinimumOperationsToReduceXToZero {
    public int minOperations(int[] nums, int x) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }

        int target = total - x;
        if (target < 0) {
            return -1;
        }
        if (target == 0) {
            return nums.length;
        }

        int n = nums.length;
        int left = 0;
        long curSum = 0;
        int best = -1;

        for (int right = 0; right < n; right++) {
            curSum += nums[right];

            while (curSum > target && left <= right) {
                curSum -= nums[left];
                left++;
            }

            if (curSum == target) {
                best = Math.max(best, right - left + 1);
            }
        }

        return best == -1 ? -1 : n - best;
    }
}
