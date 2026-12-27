package strings.greedy;

import java.util.Arrays;

// LeetCode 3016 · Minimum Number of Pushes to Type Word II
public class MinimumNumberOfPushesToTypeWordII {
    public int minimumPushes(String word) {
        int[] freq = new int[26];

        for (char c : word.toCharArray()) freq[c - 'a']++;

        Arrays.sort(freq);
        int pushes = 0;
        for (int i = 25; i >= 0; i--) {
            if (freq[i] == 0) break;
            int rank = 25 - i;
            pushes += freq[i] * (rank / 8 + 1);
        }
        return pushes;
    }
}
