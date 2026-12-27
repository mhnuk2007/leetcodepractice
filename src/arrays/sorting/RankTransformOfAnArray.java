package arrays.sorting;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

// LeetCode 1331 · Rank Transform of an Array
public class RankTransformOfAnArray {
    public int[] arrayRankTransform(int[] arr) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        Map<Integer, Integer> map = new HashMap<>();
        int rank = 0;
        for(int key : sorted){
            if(!map.containsKey(key)) rank++;
            map.putIfAbsent(key, rank);
        }
        int[] rankArr = new int[arr.length];
        for(int i = 0; i < arr.length; i++){
            rankArr[i] = map.get(arr[i]);
        }
        return rankArr;


    }
}
