package binarysearch.advanced;

// LeetCode 3296 · Minimum Number of Seconds to Make Mountain Height Zero
public class MinimumNumberOfSecondsToMakeMountainHeightZero {
    public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
        long low = 1;
        long minTime = Long.MAX_VALUE;
        for (int time : workerTimes) minTime = Math.min(minTime, time);
        long high = minTime * (long) mountainHeight * (mountainHeight + 1) / 2;
        long result = high;

        while (low <= high){
            long mid = low + (high - low) / 2;
            if (canDo(mountainHeight, workerTimes, mid)){
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return result;
    }

    public boolean canDo(int mountainHeight, int[] workerTimes, long mid) {
    long totalHeight = 0;
    for (int time : workerTimes) {
        // Find maximum x such that time * (x * (x + 1) / 2) <= mid
        long low = 0, high = mountainHeight;
        long maxHeight = 0;
        while (low <= high) {
            long midX = low + (high - low) / 2;
            // Check time * (1 + 2 + ... + midX) <= mid
            // sum = midX * (midX + 1) / 2
            if (time * midX * (midX + 1) / 2 <= mid) {
                maxHeight = midX;
                low = midX + 1;
            } else {
                high = midX - 1;
            }
        }
        totalHeight += maxHeight;
        if (totalHeight >= mountainHeight) return true;
    }
    return false;
}
}
