package binarysearch.advanced;

// LeetCode 3116 · Kth Smallest Amount With Single Denomination Combination
public class KthSmallestAmountWithSingleDenominationCombination {
    public long findKthSmallest(int[] coins, int k) {
        int n = coins.length;
        long[] subsetLcm = new long[1 << n];
        int[] signs = new int[1 << n];

        for (int mask = 1; mask < (1 << n); mask++) {
            int lowBit = mask & (-mask);
            int idx = Integer.numberOfTrailingZeros(lowBit);
            int prev = mask ^ lowBit;
            if (prev == 0) {
                subsetLcm[mask] = coins[idx];
            } else {
                subsetLcm[mask] = lcm(subsetLcm[prev], coins[idx]);
            }
            signs[mask] = (Integer.bitCount(mask) & 1) == 1 ? 1 : -1;
        }

        long lo = 1, hi = (long) minCoin(coins) * k;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (countLE(mid, subsetLcm, signs, n) >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private long countLE(long x, long[] subsetLcm, int[] signs, int n) {
        long total = 0;
        for (int mask = 1; mask < (1 << n); mask++) {
            total += signs[mask] * (x / subsetLcm[mask]);
        }
        return total;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }

    private int minCoin(int[] coins) {
        int m = coins[0];
        for (int c : coins) m = Math.min(m, c);
        return m;
    }
}
