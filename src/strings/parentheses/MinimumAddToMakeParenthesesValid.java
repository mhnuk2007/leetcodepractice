package strings.parentheses;

// LeetCode 921 · Minimum Add to Make Parentheses Valid
public class MinimumAddToMakeParenthesesValid {
    public int minAddToMakeValid(String s) {
        int open = 0, insertions = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                open++;
            } else {
                if (open > 0) {
                    open--;
                } else {
                    insertions++;
                }
            }
        }

        return insertions + open;
    }
}
