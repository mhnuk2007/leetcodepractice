package bitmanipulation;

import java.util.HashMap;
import java.util.Map;

// LeetCode 1386 · Cinema Seat Allocation
public class CinemaSeatAllocation {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        Map<Integer, Integer> rowMask = new HashMap<>();

        // Process only relevant reservations (seats 2-9)
        for (int[] reservation : reservedSeats) {
            int row = reservation[0];
            int seat = reservation[1];
            if (seat < 2 || seat > 9) continue;

            int bit = 1 << (seat - 2);
            rowMask.merge(row, bit, (a, b) -> a | b);
        }

        // Bitmasks representing the required seat blocks
        int left = 0b00001111;
        int middle = 0b00111100;
        int right = 0b11110000;

        long totalGroups = 0;

        // Evaluate groups for rows that have at least one reservation in seats 2-9
        for (int mask : rowMask.values()) {
            if ((mask & left) == 0 && (mask & right) == 0) {
                totalGroups += 2;
            } else if ((mask & left) == 0 || (mask & right) == 0 || (mask & middle) == 0) {
                totalGroups += 1;
            }
        }

        // Add 2 groups for every row that had absolutely no relevant reservations
        long untouchedRows = (long) n - rowMask.size();
        totalGroups += untouchedRows * 2;

        return (int) totalGroups;
    }
}
