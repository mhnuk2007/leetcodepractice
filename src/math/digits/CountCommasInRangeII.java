package math.digits;

// LeetCode 3871 · Count Commas in Range II
public class CountCommasInRangeII {
    public long countCommas(long n) {
        long total = 0;

        long lower = 1000L;
        while (lower <= n) {
            long upper = Math.min(n, lower * 10 - 1);
            long count = upper - lower + 1;
            int digits = String.valueOf(lower).length();
            int commasPerNumber = (digits - 1) / 3;
            total += count * commasPerNumber;

            if (lower > n / 10) break; // prevent overflow on lower *= 10
            lower *= 10;
        }

        return total;
    }
}
