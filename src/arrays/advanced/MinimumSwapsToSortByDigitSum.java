package arrays.advanced;

import java.util.Arrays;

// LeetCode 3551 · Minimum Swaps to Sort by Digit Sum
public class MinimumSwapsToSortByDigitSum {
    public int minSwaps(int[] nums) {
        int n = nums.length;
        long[] keys = new long[n];
        for (int i = 0; i < n; i++) {
            keys[i] = ((long) digitSum(nums[i]) << 47)
                    | ((long) nums[i] << 17)
                    | i;
        }
        Arrays.sort(keys);

        int[] target = new int[n];
        int mask = (1 << 17) - 1;
        for (int pos = 0; pos < n; pos++) {
            target[(int) (keys[pos] & mask)] = pos;
        }

        boolean[] visited = new boolean[n];
        int swaps = 0;
        for (int i = 0; i < n; i++) {
            if (visited[i] || target[i] == i) continue;
            int len = 0;
            int j = i;
            while (!visited[j]) {
                visited[j] = true;
                j = target[j];
                len++;
            }
            swaps += len - 1;
        }
        return swaps;
    }

    private int digitSum(int x) {
        int s = 0;
        while (x > 0) {
            s += x % 10;
            x /= 10;
        }
        return s;
    }
}
