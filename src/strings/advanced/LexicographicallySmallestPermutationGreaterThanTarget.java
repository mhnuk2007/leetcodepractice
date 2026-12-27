package strings.advanced;

// LeetCode 3720 · Lexicographically Smallest Permutation Greater Than Target
public class LexicographicallySmallestPermutationGreaterThanTarget {
    public String lexGreaterPermutation(String s, String target) {
        int n = s.length();
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }

        // 1. Match the prefix of target as far as possible
        int L = 0;
        while (L < n && count[target.charAt(L) - 'a'] > 0) {
            count[target.charAt(L) - 'a']--;
            L++;
        }

        // 2. If completely matched, step back 1 index because we need a strictly GREATER string
        if (L == n) {
            L = n - 1;
            count[target.charAt(L) - 'a']++;
        }

        // 3. Backtrack from the longest prefix to find the latest valid position to place a char > target[i]
        for (int i = L; i >= 0; i--) {
            int tChar = target.charAt(i) - 'a';
            int greaterChar = -1;

            for (int c = tChar + 1; c < 26; c++) {
                if (count[c] > 0) {
                    greaterChar = c;
                    break;
                }
            }

            if (greaterChar != -1) {
                StringBuilder sb = new StringBuilder();
                sb.append(target, 0, i);
                sb.append((char) ('a' + greaterChar));
                count[greaterChar]--;

                // Append remaining characters in ascending order
                for (int c = 0; c < 26; c++) {
                    while (count[c] > 0) {
                        sb.append((char) ('a' + c));
                        count[c]--;
                    }
                }
                return sb.toString();
            }

            // Could not place a greater char at index i; release target[i-1] back to count
            if (i > 0) {
                count[target.charAt(i - 1) - 'a']++;
            }
        }

        return "";
    }
}
