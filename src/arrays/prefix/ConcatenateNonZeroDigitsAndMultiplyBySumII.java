package arrays.prefix;

// LeetCode 3756 · Concatenate Non-Zero Digits and Multiply by Sum II
public class ConcatenateNonZeroDigitsAndMultiplyBySumII {
    private static final int MOD = 1_000_000_007;

    public int[] sumAndMultiply(String s, int[][] queries) {
        int n = s.length();

        long[] sumUpto = new long[n];
        long[] numUpto = new long[n];       // rolling concatenated value, mod MOD
        int[] nonZeroUpto = new int[n];      // count of non-zero digits so far
        long[] pow10 = new long[n + 1];

        pow10[0] = 1;
        for (int i = 1; i <= n; i++) {
            pow10[i] = (pow10[i - 1] * 10) % MOD;
        }

        int firstDigit = s.charAt(0) - '0';
        sumUpto[0] = firstDigit;
        numUpto[0] = firstDigit;              // even if 0, numUpto stays 0 either way
        nonZeroUpto[0] = firstDigit == 0 ? 0 : 1;

        for (int i = 1; i < n; i++) {
            int digit = s.charAt(i) - '0';
            if (digit == 0) {
                sumUpto[i] = sumUpto[i - 1];
                numUpto[i] = numUpto[i - 1];
                nonZeroUpto[i] = nonZeroUpto[i - 1];
            } else {
                sumUpto[i] = sumUpto[i - 1] + digit;
                numUpto[i] = (numUpto[i - 1] * 10 + digit) % MOD;
                nonZeroUpto[i] = nonZeroUpto[i - 1] + 1;
            }
        }

        int[] answer = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int l = queries[i][0];
            int r = queries[i][1];

            long sumBefore = l == 0 ? 0 : sumUpto[l - 1];
            long numBefore = l == 0 ? 0 : numUpto[l - 1];
            int nonZeroBefore = l == 0 ? 0 : nonZeroUpto[l - 1];

            long sum = sumUpto[r] - sumBefore;                 // safe, sums are small (<=9*1e5)
            int nonZeroCount = nonZeroUpto[r] - nonZeroBefore;
            long shift = pow10[nonZeroCount];

            long x = (numUpto[r] - (numBefore * shift) % MOD + MOD) % MOD;

            long ans = (x * (sum % MOD)) % MOD;
            answer[i] = (int) ans;
        }

        return answer;


    }
}
