package arrays.basics;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

// LeetCode 1291 · Sequential Digits
public class SequentialDigits {
    public List<Integer> sequentialDigits(int low, int high) {
        List<Integer> ans = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 1; i <= 9; i++) {
            queue.offer(i);
        }

        while (!queue.isEmpty()) {
            int num = queue.poll();
            if (num > high)
                continue;
            if (num >= low)
                ans.add(num);

            int lastDigit = num % 10;
            if (lastDigit < 9) {
                int next = num * 10 + (lastDigit + 1);
                if (next <= high)
                    queue.offer(next);
            }
        }
        return ans;
    }
}
