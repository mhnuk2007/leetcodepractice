package strings.parentheses;

// LeetCode 1541 · Minimum Insertions to Balance a Parentheses String
public class MinimumInsertionsToBalanceAParenthesesString {
    public int minInsertions(String s) {
        int open = 0, insertions = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                open++;
            } else {
                if (i + 1 < n && s.charAt(i + 1) == ')') {
                    i++;
                } else {
                    insertions++;
                }

                if (open > 0) {
                    open--;
                } else {
                    insertions++;
                }
            }
        }

        return insertions + 2 * open;
    }
}
