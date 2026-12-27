package math.gametheory;

// LeetCode 2029 · Stone Game IX
public class StoneGameIX {
    public boolean stoneGameIX(int[] stones) {
        int[] count = new int[3];
        for (int stone : stones) {
            count[stone % 3]++;
        }

        int c0 = count[0], c1 = count[1], c2 = count[2];

        if (c1 == 0 || c2 == 0) {
            int nonZero = Math.max(c1, c2);
            return (c0 % 2 == 1) && (nonZero >= 3);
        } else {
            int diff = Math.abs(c1 - c2);
            return (c0 % 2 == 0) || (diff >= 3);
        }
    }
}
