package dp.optimization;

// LeetCode 2472 · Maximum Number of Non-overlapping Palindrome Substrings
public class MaximumNumberOfNonOverlappingPalindromeSubstrings {
    public int maxPalindromes(String s, int k) {
        int n = s.length();

        boolean[][] isPalindrome = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            isPalindrome[i][i] = true;
        }
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j)) {
                    isPalindrome[i][j] = (len == 2) || isPalindrome[i + 1][j - 1];
                }
            }
        }

        int[] dp = new int[n + 1];

        for (int i = 0; i < n; i++) {
            dp[i + 1] = Math.max(dp[i + 1], dp[i]);

            // Find the shortest palindrome starting at i with length >= k
            for (int end = i + k - 1; end < n; end++) {
                if (isPalindrome[i][end]) {
                    dp[end + 1] = Math.max(dp[end + 1], dp[i] + 1);
                    break; // shortest valid palindrome found; picking it is always optimal
                }
            }
        }

        return dp[n];
    }
}
