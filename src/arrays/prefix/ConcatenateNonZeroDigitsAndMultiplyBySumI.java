package arrays.prefix;

// LeetCode 3754 · Concatenate Non-Zero Digits and Multiply by Sum I
public class ConcatenateNonZeroDigitsAndMultiplyBySumI {
    public long sumAndMultiply(int n) {
        long num = 0;
        long sum = 0;

        for(char c : String.valueOf(n).toCharArray()){
            if(c != '0'){
                int digit = c - '0';
                num = num * 10 + digit;
                sum += digit;
            }
        }
        return num * sum;

    }
}
