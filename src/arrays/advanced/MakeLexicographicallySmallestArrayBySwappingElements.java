package arrays.advanced;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

// LeetCode 2948 · Make Lexicographically Smallest Array by Swapping Elements
public class MakeLexicographicallySmallestArrayBySwappingElements {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n = nums.length;

        int[][] indexed = new int[n][2];
        for (int i = 0; i < n; i++) {
            indexed[i][0] = nums[i];
            indexed[i][1] = i;
        }

        Arrays.sort(indexed, (a, b) -> Integer.compare(a[0], b[0]));

        int[] result = new int[n];
        int i = 0;

        while (i < n) {
            int j = i;

            while (j + 1 < n && indexed[j + 1][0] - indexed[j][0] <= limit) {
                j++;
            }

            List<Integer> originalIndices = new ArrayList<>();
            for (int k = i; k <= j; k++) {
                originalIndices.add(indexed[k][1]);
            }

            Collections.sort(originalIndices);

            for (int k = 0; k <= j - i; k++) {
                result[originalIndices.get(k)] = indexed[i + k][0];
            }

            i = j + 1;
        }

        return result;
    }
}
