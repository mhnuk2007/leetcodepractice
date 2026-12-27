package interval;

// LeetCode 2409 · Count Days Spent Together
public class CountDaysSpentTogether {
    private static final int[] PREFIX = {0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334};

    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        int start = Math.max(day(arriveAlice), day(arriveBob));
        int end = Math.min(day(leaveAlice), day(leaveBob));
        return Math.max(0, end - start + 1);
    }

    private int day(String s) {
        int month = (s.charAt(0) - '0') * 10 + (s.charAt(1) - '0');
        int date = (s.charAt(3) - '0') * 10 + (s.charAt(4) - '0');
        return PREFIX[month - 1] + date;
    }
}
