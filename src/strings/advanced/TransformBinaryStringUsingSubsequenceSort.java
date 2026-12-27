package strings.advanced;

import java.util.ArrayList;
import java.util.List;

// LeetCode 3998 · Transform Binary String Using Subsequence Sort
public class TransformBinaryStringUsingSubsequenceSort {
    public boolean[] transformStr(String s, String[] strs) {
        int n = s.length();
        int[] sPrefixOnes = new int[n + 1];
        for (int i = 0; i < n; i++)
            sPrefixOnes[i + 1] = sPrefixOnes[i] + (s.charAt(i) == '1' ? 1 : 0);
        int totalOnes = sPrefixOnes[n];
        boolean[] ans = new boolean[strs.length];
        for (int idx = 0; idx < strs.length; idx++) {
            String t = strs[idx];
            int fixedOnes = 0;
            List<Integer> questionPositions = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                char c = t.charAt(i);
                if (c == '1') fixedOnes++;
                else if (c == '?') questionPositions.add(i);
            }
            int numQuestion = questionPositions.size();
            int k = totalOnes - fixedOnes;
            if (k < 0 || k > numQuestion) {
                ans[idx] = false;
                continue;
            }
            boolean[] isOne = new boolean[n];
            for (int i = 0; i < n; i++)
                if (t.charAt(i) == '1') isOne[i] = true;
            for (int i = numQuestion - k; i < numQuestion; i++)
                isOne[questionPositions.get(i)] = true;
            int runningOnes = 0;
            boolean valid = true;
            for (int i = 0; i < n; i++) {
                if (isOne[i]) runningOnes++;
                if (runningOnes > sPrefixOnes[i + 1]) {
                    valid = false;
                    break;
                }
            }
            ans[idx] = valid;
        }
        return ans;

    }
}
