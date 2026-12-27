package arrays.greedy;

// LeetCode 2091 · Removing Minimum and Maximum From Array
public class RemovingMinimumAndMaximumFromArray {
    public int minimumDeletions(int[] nums) {
        int n = nums.length;
        if (n == 1) return 1;

        int minIdx = 0;
        int maxIdx = 0;

        for (int i = 1; i < n; i++) {
            if (nums[i] < nums[minIdx]) {
                minIdx = i;
            }
            if (nums[i] > nums[maxIdx]) {
                maxIdx = i;
            }
        }

        int a = Math.min(minIdx, maxIdx);
        int b = Math.max(minIdx, maxIdx);

        int bothFromLeft = b + 1;
        int bothFromRight = n - a;
        int fromBothEnds = (a + 1) + (n - b);

        return Math.min(bothFromLeft, Math.min(bothFromRight, fromBothEnds));
    }
}
