package strings.advanced;

// LeetCode 3734 · Lexicographically Smallest Palindromic Permutation Greater Than Target
public class LexicographicallySmallestPalindromicPermutationGreaterThanTarget {
    public String lexPalindromicPermutation(String s, String target) {
        int n = s.length();
        int[] count = new int[26];
        for (char c : s.toCharArray())
            count[c - 'a']++;

        int oddCount = 0, oddChar = -1;
        for (int c = 0; c < 26; c++) {
            if (count[c] % 2 == 1) {
                oddCount++;
                oddChar = c;
            }
        }
        if (n % 2 == 0 && oddCount > 0)
            return "";
        if (n % 2 == 1 && oddCount != 1)
            return "";

        int[] half = new int[26];
        for (int c = 0; c < 26; c++)
            half[c] = count[c] / 2;

        int halfLen = n / 2;

        int[] halfCopy = half.clone();
        int L = 0;
        while (L < halfLen && halfCopy[target.charAt(L) - 'a'] > 0) {
            halfCopy[target.charAt(L) - 'a']--;
            L++;
        }

        if (L == halfLen) {
            StringBuilder sb = new StringBuilder();
            sb.append(target, 0, halfLen);
            if (n % 2 == 1)
                sb.append((char) ('a' + oddChar));
            for (int i = halfLen - 1; i >= 0; i--)
                sb.append(sb.charAt(i));
            String candidate = sb.toString();
            if (candidate.compareTo(target) > 0) {
                return candidate;
            }
            L = halfLen - 1;
            halfCopy = half.clone();
            for (int i = 0; i < L; i++) {
                halfCopy[target.charAt(i) - 'a']--;
            }
        }

        for (int i = L; i >= 0; i--) {
            int tChar = target.charAt(i) - 'a';
            int greaterChar = -1;
            for (int c = tChar + 1; c < 26; c++) {
                if (halfCopy[c] > 0) {
                    greaterChar = c;
                    break;
                }
            }
            if (greaterChar != -1) {
                StringBuilder left = new StringBuilder();
                left.append(target, 0, i);
                left.append((char) ('a' + greaterChar));
                halfCopy[greaterChar]--;
                for (int c = 0; c < 26; c++) {
                    while (halfCopy[c] > 0) {
                        left.append((char) ('a' + c));
                        halfCopy[c]--;
                    }
                }
                StringBuilder full = new StringBuilder(left);
                if (n % 2 == 1)
                    full.append((char) ('a' + oddChar));
                for (int k = halfLen - 1; k >= 0; k--)
                    full.append(left.charAt(k));
                return full.toString();
            }
            if (i > 0) {
                halfCopy[target.charAt(i - 1) - 'a']++;
            }
        }

        return "";

    }
}
