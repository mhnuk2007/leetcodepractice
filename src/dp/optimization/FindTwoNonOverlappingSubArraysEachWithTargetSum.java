package dp.optimization;

import java.util.Arrays;

// LeetCode 1477 · Find Two Non-overlapping Sub-arrays Each With Target Sum
public class FindTwoNonOverlappingSubArraysEachWithTargetSum {
    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length;

        int[] minLenEndingBy = new int[n];
        Arrays.fill(minLenEndingBy, Integer.MAX_VALUE);

        int left = 0;
        long sum = 0;
        int best = Integer.MAX_VALUE;
        int result = Integer.MAX_VALUE;

        for (int right = 0; right < n; right++) {
            sum += arr[right];

            while (sum > target) {
                sum -= arr[left];
                left++;
            }

            if (sum == target) {
                int currLen = right - left + 1;

                if (left > 0 && minLenEndingBy[left - 1] != Integer.MAX_VALUE) {
                    result = Math.min(result, minLenEndingBy[left - 1] + currLen);
                }

                best = Math.min(best, currLen);
            }

            minLenEndingBy[right] = best;
        }

        return result == Integer.MAX_VALUE ? -1 : result;
    }
}
