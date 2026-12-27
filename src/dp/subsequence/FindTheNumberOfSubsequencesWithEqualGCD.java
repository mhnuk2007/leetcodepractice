package dp.subsequence;

import java.util.Arrays;

// LeetCode 3336 · Find the Number of Subsequences With Equal GCD
public class FindTheNumberOfSubsequencesWithEqualGCD {
    final static int MOD = 1_000_000_007;
    int n;
    int[] nums;
    int[][][] dp;
    public int subsequencePairCount(int[] nums) {
        this.n = nums.length;
        this.nums = nums;
        dp = new int[n+1][201][201];
        for(int i = 0; i <= n; i++){
            for(int j = 0; j <= 200; j++){
                Arrays.fill(dp[i][j], -1);
            }

        }
        return dfs(0, 0, 0);
    }
    int dfs(int idx, int g1, int g2){
        if(idx == n) return g1 == g2 && g1 != 0 ? 1 : 0;
        if(dp[idx][g1][g2] != -1) return  dp[idx][g1][g2];

        int num = nums[idx];
        long skip = dfs(idx + 1, g1, g2);
        long first = dfs(idx + 1, gcd(g1, num), g2);
        long second = dfs(idx + 1, g1, gcd(g2, num));
        return dp[idx][g1][g2] = (int)((skip + first + second) % MOD);
    }

    int gcd(int x, int y){
        if(y == 0) return x;
        return gcd(y, x % y);
    }
}
