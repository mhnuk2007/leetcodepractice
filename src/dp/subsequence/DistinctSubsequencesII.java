package dp.subsequence;

// LeetCode 940 · Distinct Subsequences II
public class DistinctSubsequencesII {
    public int distinctSubseqII(String s) {
        final int MOD = 1_000_000_007;
        int n = s.length();

        long dp = 0;
        long[] last = new long[26];

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';

            long newTotal = (dp + 1) % MOD;

            dp = (dp - last[c] + newTotal + MOD) % MOD;

            last[c] = newTotal;
        }

        return (int) dp;
    }
}
