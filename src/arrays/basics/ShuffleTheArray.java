package arrays.basics;

// LeetCode 1470 · Shuffle the Array
public class ShuffleTheArray {
    public int[] shuffle(int[] nums, int n) {
        int[] result = new int[2*n];
        int i = 0, j = 0;
        while (j < n){
            result[i] = nums[j];
            result[i + 1] = nums[j + n];
            i = i +2;
            j = j + 1;
        }

        return result;

    }
}
