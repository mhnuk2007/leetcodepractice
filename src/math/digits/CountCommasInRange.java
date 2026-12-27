package math.digits;

// LeetCode 3870 · Count Commas in Range
public class CountCommasInRange {
    public int countCommas(int n) {
        int total = 0;

        for (long lower = 1000; lower <= n; lower *= 10) {
            long upper = Math.min(n, lower * 10 - 1);
            long count = upper - lower + 1;
            int digits = String.valueOf(lower).length();
            int commasPerNumber = (digits - 1) / 3;
            total += count * commasPerNumber;
        }

        return total;
    }
}
