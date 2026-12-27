package dp.optimization;

// LeetCode 3993 · Maximum Value of an Alternating Sequence
public class MaximumValueOfAnAlternatingSequence {
    public long maximumValue(int n, int s, int m) {
        if (n == 1) return s;
        long best = s;
        best = Math.max(best, computeMax(n, s, m, true));
        best = Math.max(best, computeMax(n, s, m, false));
        return best;
    }

    private long computeMax(int n, long s, long m, boolean upFirst){
        int k = n - 1;
        int upSteps;

        if(upFirst) upSteps = (k + 1) / 2;
        else upSteps = k / 2;

        if(upSteps == 0) return s;

        long downStepsBeforeLastUp = upSteps - 1;
        return s + (long) upSteps * m - downStepsBeforeLastUp;
    }
}
