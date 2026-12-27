package arrays.basics;

// LeetCode 2778 · Sum of Squares of Special Elements
public class SumOfSquaresOfSpecialElements {
    public int sumOfSquares(int[] nums) {
        int n = nums.length;
        int sum = 0;

        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                int a = nums[i - 1];
                sum += a * a;

                int j = n / i;
                if (j != i) {
                    int b = nums[j - 1];
                    sum += b * b;
                }
            }
        }

        return sum;
    }
}
