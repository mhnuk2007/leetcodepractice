package slidingwindow;

// LeetCode 2904 · Shortest and Lexicographically Smallest Beautiful String
public class ShortestAndLexicographicallySmallestBeautifulString {
    public String shortestBeautifulSubstring(String s, int k) {
        int n = s.length();
        String result = "";
        int minLen = Integer.MAX_VALUE;

        int left = 0, ones = 0;
        for (int right = 0; right < n; right++) {
            if (s.charAt(right) == '1') {
                ones++;
            }

            // Shrink from the left while we still have exactly k ones
            while (ones == k) {
                int len = right - left + 1;
                if (len < minLen) {
                    minLen = len;
                    result = s.substring(left, right + 1);
                } else if (len == minLen) {
                    String candidate = s.substring(left, right + 1);
                    if (candidate.compareTo(result) < 0) {
                        result = candidate;
                    }
                }

                if (s.charAt(left) == '1') {
                    ones--;
                }
                left++;
            }
        }

        return result;
    }
}
