package arrays.greedy;

// LeetCode 3723 · Maximize Sum of Squares of Digits
public class MaximizeSumOfSquaresOfDigits {
    public String maxSumOfSquares(int num, int sum) {
        if (sum > 9 * num) return "";

        int nines = sum / 9;
        int rem = sum % 9;

        StringBuilder sb = new StringBuilder(num);
        for (int i = 0; i < nines; i++) sb.append('9');

        int left = num - nines;
        if (left > 0) {
            sb.append((char) ('0' + rem));
            for (int i = 1; i < left; i++) sb.append('0');
        }

        return sb.toString();
    }
}
