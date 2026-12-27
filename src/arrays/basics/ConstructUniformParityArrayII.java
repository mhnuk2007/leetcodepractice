package arrays.basics;

// LeetCode 3876 · Construct Uniform Parity Array II
public class ConstructUniformParityArrayII {
    public boolean uniformArray(int[] nums1) {
        int minVal = Integer.MAX_VALUE;
        boolean hasOdd = false;

        for (int num : nums1) {
            minVal = Math.min(minVal, num);
            if (num % 2 == 1) {
                hasOdd = true;
            }
        }

        if (minVal % 2 == 1) {
            return true;
        }

        return !hasOdd;
    }
}
