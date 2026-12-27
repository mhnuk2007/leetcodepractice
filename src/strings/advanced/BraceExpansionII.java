package strings.advanced;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// LeetCode 1096 · Brace Expansion II
public class BraceExpansionII {
    private int pos;
    private String expr;

    public List<String> braceExpansionII(String expression) {
        this.expr = expression;
        this.pos = 0;
        Set<String> result = parseUnion();
        List<String> answer = new ArrayList<>(result);
        Collections.sort(answer);
        return answer;
    }

    // Handles comma-separated concatenation terms: e1,e2,e3,...
    private Set<String> parseUnion() {
        Set<String> result = new HashSet<>();
        result.addAll(parseConcat());
        while (pos < expr.length() && expr.charAt(pos) == ',') {
            pos++; // skip comma
            result.addAll(parseConcat());
        }
        return result;
    }

    // Handles concatenation of terms: term term term...
    private Set<String> parseConcat() {
        List<Set<String>> factors = new ArrayList<>();
        while (pos < expr.length() && expr.charAt(pos) != ',' && expr.charAt(pos) != '}') {
            factors.add(parseTerm());
        }

        Set<String> result = new HashSet<>();
        result.add("");
        for (Set<String> factor : factors) {
            Set<String> next = new HashSet<>();
            for (String prefix : result) {
                for (String suffix : factor) {
                    next.add(prefix + suffix);
                }
            }
            result = next;
        }
        return result;
    }

    // Handles a single term: either a lowercase letter, or a {...} group
    private Set<String> parseTerm() {
        if (expr.charAt(pos) == '{') {
            pos++; // skip '{'
            Set<String> result = parseUnion();
            pos++; // skip '}'
            return result;
        } else {
            // parse a run of lowercase letters as a single word
            int start = pos;
            while (pos < expr.length() && Character.isLowerCase(expr.charAt(pos))) {
                pos++;
            }
            Set<String> result = new HashSet<>();
            result.add(expr.substring(start, pos));
            return result;
        }
    }
}
