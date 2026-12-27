package strings.parentheses;

// LeetCode 1021 · Remove Outermost Parentheses
public class RemoveOutermostParentheses {
    public String removeOuterParentheses(String s) {
        StringBuilder sb = new StringBuilder(s.length());
        int depth = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                if (depth++ > 0) sb.append(c);
            } else {
                if (--depth > 0) sb.append(c);
            }
        }

        return sb.toString();
    }
}
