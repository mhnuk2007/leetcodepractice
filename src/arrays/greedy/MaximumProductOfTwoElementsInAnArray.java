package arrays.greedy;

// LeetCode 1464 · Maximum Product of Two Elements in an Array
public class MaximumProductOfTwoElementsInAnArray {
    public int maxProduct(int[] nums) {
        int first = 0, second = 0;
        int i = 0;
        while (i < nums.length){
            if (nums[i] > first){
                second = first;
                first = nums[i];
            }
            else if(nums[i] > second) second = nums[i];
            i++;

        }
        return (first - 1) * (second - 1);
    }
}
