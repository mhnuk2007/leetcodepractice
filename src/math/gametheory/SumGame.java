package math.gametheory;

// LeetCode 1927 · Sum Game
public class SumGame {
    public boolean sumGame(String num) {
        int n = num.length();
        int half = n / 2;

        long sumFirst = 0, sumSecond = 0;
        int qFirst = 0, qSecond = 0;

        for (int i = 0; i < half; i++) {
            char c = num.charAt(i);
            if (c == '?') qFirst++;
            else sumFirst += c - '0';
        }

        for (int i = half; i < n; i++) {
            char c = num.charAt(i);
            if (c == '?') qSecond++;
            else sumSecond += c - '0';
        }

        int totalQ = qFirst + qSecond;
        long diff = sumFirst - sumSecond;

        if (totalQ % 2 == 1) {
            return true;
        }

        return diff != (long) 9 * (qSecond - qFirst) / 2;
    }
}
