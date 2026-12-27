package arrays.counting;

import java.util.List;

// LeetCode 2913 · Subarrays Distinct Element Sum of Squares I
public class SubarraysDistinctElementSumOfSquaresI {
    public int sumCounts(List<Integer> nums) {
        int n = nums.size();
        int total = 0;

        for (int i = 0; i < n; i++) {
            boolean[] seen = new boolean[101];
            int distinct = 0;

            for (int j = i; j < n; j++) {
                int x = nums.get(j);
                if (!seen[x]) {
                    seen[x] = true;
                    distinct++;
                }
                total += distinct * distinct;
            }
        }

        return total;
    }
}
