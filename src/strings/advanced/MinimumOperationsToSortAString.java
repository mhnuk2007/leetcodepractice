package strings.advanced;

// LeetCode 3863 · Minimum Operations to Sort a String
public class MinimumOperationsToSortAString {
    public int minOperations(String s) {
        int n = s.length();
        boolean sorted = true;
        char min = 'z', max = 'a';
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (i > 0 && s.charAt(i - 1) > c) sorted = false;
            if (c < min) min = c;
            if (c > max) max = c;
        }
        if (sorted) return 0;
        if (n == 2) return -1;
        char first = s.charAt(0), last = s.charAt(n - 1);
        if (first == min || last == max) return 1;
        int minCount = 0, maxCount = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == min) minCount++;
            if (s.charAt(i) == max) maxCount++;
        }
        if (first == max && maxCount == 1 && last == min && minCount == 1) return 3;
        return 2;
    }
}
