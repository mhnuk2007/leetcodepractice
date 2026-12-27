package arrays.basics;

// LeetCode 628 · Maximum Product of Three Numbers
public class MaximumProductOfThreeNumbers {
    public int maximumProduct(int[] nums) {
        int max1 = -1000, max2 = -1000, max3 = -1000;
        int min1 = 1000, min2 = 1000;
        int i = 0;
        while (i < nums.length){
            if (nums[i] > max1){
                max3 = max2;
                max2 = max1;
                max1 = nums[i];
            }
            else if(nums[i] > max2) {
                max3 = max2;
                max2 = nums[i];
            }
            else if(nums[i] > max3) max3 = nums[i];
            if(nums[i] < min1){
                min2 = min1;
                min1 = nums[i];
            }
            else if(nums[i] < min2)
                min2 = nums[i];

            i++;

        }
        return Math.max(max1 * max2 * max3, max1 * min1 * min2);
    }
}
