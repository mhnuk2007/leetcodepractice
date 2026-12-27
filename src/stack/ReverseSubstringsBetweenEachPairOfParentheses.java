package stack;

import java.util.ArrayDeque;
import java.util.Deque;

// LeetCode 1190 · Reverse Substrings Between Each Pair of Parentheses
public class ReverseSubstringsBetweenEachPairOfParentheses {
    public String reverseParentheses(String s) {
        int n = s.length();
        int[] pair = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c == '(') {
                stack.push(i);
            } else if (c == ')') {
                int j = stack.pop();
                pair[i] = j;
                pair[j] = i;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int cur = 0, dir = 1; cur < n; cur += dir) {
            char c = s.charAt(cur);
            if (c == '(' || c == ')') {
                cur = pair[cur];
                dir = -dir;

                } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
