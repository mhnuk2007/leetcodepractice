package binarysearch.advanced;

// LeetCode 875 · Koko Eating Bananas
public class KokoEatingBananas {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        for (int p : piles) right = Math.max(right, p);

        while(left < right){
            int mid = left + (right - left) / 2;
            if (isValid(piles, h, mid)) right = mid;
            else left = mid + 1;
        }
        return left;
    }

    private boolean isValid(int[] piles, int totalHours, int speed){
        long hoursConsumed = 0;

        for (int pile : piles){
        hoursConsumed += (pile + speed - 1) / speed;

        }

        return hoursConsumed <= totalHours;

    }
}
