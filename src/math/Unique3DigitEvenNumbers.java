package math;

// LeetCode 3483 · Unique 3-Digit Even Numbers
public class Unique3DigitEvenNumbers {
    public int totalNumbers(int[] digits) {
        int[] count = new int[10];
        for (int d : digits) {
            count[d]++;
        }

        int total = 0;

        for (int h = 1; h <= 9; h++) {
            if (count[h] == 0) continue;
            for (int t = 0; t <= 9; t++) {
                if (count[t] == 0) continue;
                for (int u = 0; u <= 8; u += 2) {
                    if (count[u] == 0) continue;

                    int needH = 1 + (t == h ? 1 : 0) + (u == h ? 1 : 0);
                    int needT = (h == t ? 1 : 0) + 1 + (u == t ? 1 : 0);
                    int needU = (h == u ? 1 : 0) + (t == u ? 1 : 0) + 1;

                    if (count[h] >= needH && count[t] >= needT && count[u] >= needU) {
                        total++;
                    }
                }
            }
        }

        return total;
    }
}
