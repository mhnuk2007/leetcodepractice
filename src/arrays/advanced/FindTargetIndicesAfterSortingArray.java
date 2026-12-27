package arrays.advanced;

import java.util.ArrayList;
import java.util.List;

// LeetCode 2089 · Find Target Indices After Sorting Array
public class FindTargetIndicesAfterSortingArray {
    public List<Integer> targetIndices(int[] nums, int target) {
        int less = 0, equal = 0;
        for (int x : nums) {
            if (x < target) less++;
            else if (x == target) equal++;
        }

        List<Integer> res = new ArrayList<>(equal);
        for (int i = 0; i < equal; i++) {
            res.add(less + i);
        }
        return res;
    }
}
