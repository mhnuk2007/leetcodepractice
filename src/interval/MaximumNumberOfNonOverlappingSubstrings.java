package interval;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// LeetCode 1520 · Maximum Number of Non-Overlapping Substrings
public class MaximumNumberOfNonOverlappingSubstrings {
    public List<String> maxNumOfSubstrings(String s) {
        int n = s.length();
        int[] firstOcc = new int[26];
        int[] lastOcc = new int[26];
        Arrays.fill(firstOcc, -1);

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            if (firstOcc[c] == -1) firstOcc[c] = i;
            lastOcc[c] = i;
        }

        int[] start = new int[26];
        int[] end = new int[26];

        for (int c = 0; c < 26; c++) {
            if (firstOcc[c] == -1) continue;

            int lo = firstOcc[c];
            int hi = lastOcc[c];

            int i = lo;
            while (i <= hi) {
                int ch = s.charAt(i) - 'a';
                if (firstOcc[ch] < lo) {
                    lo = -1;
                    break;
                }
                hi = Math.max(hi, lastOcc[ch]);
                i++;
            }

            if (lo == -1) {
                start[c] = -1;
            } else {
                start[c] = lo;
                end[c] = hi;
            }
        }

        List<int[]> intervals = new ArrayList<>();
        Set<Long> seen = new HashSet<>();
        for (int c = 0; c < 26; c++) {
            if (firstOcc[c] == -1 || start[c] == -1) continue;
            long key = (long) start[c] * 100000 + end[c];
            if (!seen.contains(key)) {
                seen.add(key);
                intervals.add(new int[]{start[c], end[c]});
            }
        }

        intervals.sort((a, b) -> a[1] - b[1]);

        List<String> result = new ArrayList<>();
        int lastEnd = -1;
        for (int[] interval : intervals) {
            if (interval[0] > lastEnd) {
                result.add(s.substring(interval[0], interval[1] + 1));
                lastEnd = interval[1];
            }
        }

        return result;
    }
}
