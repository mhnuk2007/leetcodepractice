package arrays.basics;

// LeetCode 905 · Sort Array By Parity
public class SortArrayByParity {
    public int[] sortArrayByParity(int[] nums) {
        int i = 0;
        int j = 0;
        while (j < nums.length) {
            if (nums[j] % 2 == 0) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
            }
        j++;
    }

    return nums;
    }
}
