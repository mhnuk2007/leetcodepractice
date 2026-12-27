package hashing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// LeetCode 3471 · Find the Largest Almost Missing Integer
public class FindTheLargestAlmostMissingInteger {
    public int largestInteger(int[] nums, int k) {
        int n = nums.length;

        // Map each value to a list of its occurrence indices
        Map<Integer, List<Integer>> occurrences = new HashMap<>();
        for (int i = 0; i < n; i++) {
            occurrences.computeIfAbsent(nums[i], x -> new ArrayList<>()).add(i);
        }

        int result = -1;

        for (Map.Entry<Integer, List<Integer>> entry : occurrences.entrySet()) {
            int val = entry.getKey();
            List<Integer> positions = entry.getValue();

            int windowCount = 0;
            int mergedStart = -1, mergedEnd = -1;

            // Merge valid window start-intervals for the current value
            for (int p : positions) {
                int lo = Math.max(0, p - k + 1);
                int hi = Math.min(n - k, p);

                if (mergedStart == -1) {
                    mergedStart = lo;
                    mergedEnd = hi;
                } else if (lo <= mergedEnd + 1) {
                    // Overlapping or adjacent intervals can be merged
                    mergedEnd = Math.max(mergedEnd, hi);
                } else {
                    windowCount += (mergedEnd - mergedStart + 1);
                    mergedStart = lo;
                    mergedEnd = hi;
                }
            }
            if (mergedStart != -1) {
                windowCount += (mergedEnd - mergedStart + 1);
            }

            // If the value appears in exactly one size-k window, consider it
            if (windowCount == 1) {
                result = Math.max(result, val);
            }
        }

        return result;
    }
}
