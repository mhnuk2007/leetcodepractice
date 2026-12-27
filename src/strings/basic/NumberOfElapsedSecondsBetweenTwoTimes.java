package strings.basic;

// LeetCode 3986 · Number of Elapsed Seconds Between Two Times
public class NumberOfElapsedSecondsBetweenTwoTimes {
    public int secondsBetweenTimes(String startTime, String endTime) {
        return calculateSeconds(endTime) - calculateSeconds(startTime);
    }
    private int calculateSeconds(String s){
        return Integer.parseInt(s.substring(0, 2)) * 3600 + Integer.parseInt(s.substring(3, 5)) * 60 + Integer.parseInt(s.substring(6));
    }
}
