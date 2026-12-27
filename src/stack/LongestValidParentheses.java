package stack;

import java.util.ArrayDeque;
import java.util.Deque;

// LeetCode 32 · Longest Valid Parentheses
public class LongestValidParentheses {
    public int longestValidParentheses(String s) {
        int n = s.length();
        int maxLen = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLen = Math.max(maxLen, i - stack.peek());
                }
            }
        }
        return maxLen;
    }
}
