package strings.advanced;

// LeetCode 5 · Longest Palindromic Substring
public class LongestPalindromicSubstring {

    public String longestPalindrome(String s) {

        int n = s.length();

        if(n <= 1)
            return s;

        boolean[][] dp = new boolean[n][n];

        int start = 0;
        int maxLen = 1;

        // length 1 palindromes
        for(int i = 0; i < n; i++) {
            dp[i][i] = true;
        }

        for(int L = 2; L <= n; L++) {

            for(int i = 0; i <= n - L; i++) {

                int j = i + L - 1;

                if(s.charAt(i) == s.charAt(j)) {

                    if(L == 2 || dp[i + 1][j - 1]) {

                        dp[i][j] = true;

                        if(L > maxLen) {
                            maxLen = L;
                            start = i;
                        }
                    }
                }
            }
        }

        return s.substring(start, start + maxLen);
    }
}
