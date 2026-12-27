package math;

// LeetCode 3886 · Sum of Sortable Integers
public class SumOfSortableIntegers {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int total = 0;

        for (int k = 1; k <= n; k++) {
            if (n % k != 0) continue;
            if (check(nums, n, k)) total += k;
        }
        return total;
    }

    private boolean check(int[] a, int n, int k) {
        int prevMax = Integer.MIN_VALUE;

        for (int s = 0; s < n; s += k) {
            int descents = 0;
            int min = a[s];
            int max = a[s];

            for (int i = s; i < s + k - 1; i++) {
                if (a[i] > a[i + 1]) {
                    if (++descents > 1) return false;
                }
                if (a[i + 1] < min) min = a[i + 1];
                if (a[i + 1] > max) max = a[i + 1];
            }
            if (a[s + k - 1] > a[s]) {
                if (++descents > 1) return false;
            }

            if (min < prevMax) return false;
            prevMax = max;
        }
        return true;
    }
}
