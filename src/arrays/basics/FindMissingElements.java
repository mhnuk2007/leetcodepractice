package arrays.basics;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// LeetCode 3731 · Find Missing Elements
public class FindMissingElements {
    public List<Integer> findMissingElements(int[] nums) {
        Set<Integer> existing = new HashSet<>();
        int min = nums[0];
        int max = nums[0];
        for(int num : nums){
            min = Math.min(min, num);
            max = Math.max(max, num);
            existing.add(num);
        }

        List<Integer> missing = new ArrayList<>();

        for(int i = min + 1; i < max; i++){
            if (!existing.contains(i)) missing.add(i);
        }

        return missing;

    }
}
