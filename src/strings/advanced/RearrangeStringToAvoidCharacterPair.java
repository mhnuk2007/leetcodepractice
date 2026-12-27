package strings.advanced;

// LeetCode 3992 · Rearrange String to Avoid Character Pair
public class RearrangeStringToAvoidCharacterPair {
    public String rearrangeString(String s, char x, char y) {
        int xCount = 0; int yCount = 0;

        StringBuilder sb = new StringBuilder();
        for(char c : s.toCharArray()){
            if (c == x) xCount++;
            else if (c == y) yCount++;
            else sb.append(c);
        }


        StringBuilder ans = new StringBuilder();
        ans.append(sb);
        for (int i = 0; i < yCount; i++) ans.append(y);
        for (int i = 0; i < xCount; i++) ans.append(x);

        return ans.toString();

    }
}
