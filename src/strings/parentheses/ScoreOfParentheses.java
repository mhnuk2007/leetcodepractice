package strings.parentheses;

// LeetCode 856 · Score of Parentheses
public class ScoreOfParentheses {
    public int scoreOfParentheses(String s) {
        int score = 0, depth = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                depth++;
            } else {
                depth--;
                if (s.charAt(i - 1) == '(') {
                    score += 1 << depth;
                }
            }
        }

        return score;
    }
}
