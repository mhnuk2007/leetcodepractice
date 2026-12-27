package hashing;

import java.util.HashSet;
import java.util.Set;

// LeetCode 3718 · Smallest Missing Multiple of K
public class SmallestMissingMultipleOfK {
    public int missingMultiple(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int multiple = k;
        while (set.contains(multiple)) {
            multiple += k;
        }

        return multiple;
    }
}
