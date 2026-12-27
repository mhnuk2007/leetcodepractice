package arrays.advanced;

import java.util.ArrayList;
import java.util.Arrays;

// LeetCode 3072 · Distribute Elements Into Two Arrays II
public class DistributeElementsIntoTwoArraysII {
    public int[] resultArray(int[] nums) {
        int n = nums.length;

        // 1. Fast Coordinate Compression
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        // Deduplicate the sorted array
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[m++] = sorted[i];
            }
        }

        // 2. Initialize Single Fenwick Tree (1-based indexing)
        int[] bit = new int[m + 1];

        // 3. Pre-allocate primitive arrays to avoid ArrayList boxing overhead
        int[] arr1 = new int[n];
        int[] arr2 = new int[n];
        int size1 = 0, size2 = 0;

        // Process the first two elements
        arr1[size1++] = nums[0];
        update(bit, getRank(sorted, m, nums[0]), 1);

        arr2[size2++] = nums[1];
        update(bit, getRank(sorted, m, nums[1]), -1);

        // 4. Core simulation loop
        for (int i = 2; i < n; i++) {
            int val = nums[i];
            int rank = getRank(sorted, m, val);

            // Mathematical shortcut: greaterCount(arr1) - greaterCount(arr2)
            int diff = (size1 - size2) - query(bit, rank);

            if (diff > 0 || (diff == 0 && size1 <= size2)) {
                arr1[size1++] = val;
                update(bit, rank, 1);
            } else {
                arr2[size2++] = val;
                update(bit, rank, -1);
            }
        }

        // 5. Blazing fast native memory concatenation
        int[] result = new int[n];
        System.arraycopy(arr1, 0, result, 0, size1);
        System.arraycopy(arr2, 0, result, size1, size2);

        return result;
    }

    // Custom binary search - slightly faster than Arrays.binarySearch
    private int getRank(int[] sorted, int m, int val) {
        int l = 0, r = m - 1;
        while (l <= r) {
            int mid = (l + r) >>> 1;
            if (sorted[mid] == val) return mid + 1;

            if (sorted[mid] < val) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return l + 1;
    }

    // Fenwick Tree point update
    private void update(int[] bit, int rank, int delta) {
        for (int i = rank; i < bit.length; i += i & -i) {
            bit[i] += delta;
        }
    }

    // Fenwick Tree prefix sum query
    private int query(int[] bit, int rank) {
        int sum = 0;
        for (int i = rank; i > 0; i -= i & -i) {
            sum += bit[i];
        }
        return sum;
    }
}
