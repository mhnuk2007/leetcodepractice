package math;

// LeetCode 1979 · Find Greatest Common Divisor of Array
public class FindGreatestCommonDivisorOfArray {
    public int findGCD(int[] nums) {
        int max = 0;
        int min = 1001;
        for (int num : nums){
            if (num > max) max = num;
            if (num < min) min = num;
        }

        while(min != 0){
            int temp = min;
            min = max % min;
            max = temp;

        }
        return max;

    }
}
