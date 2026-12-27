package arrays.basics;

// LeetCode 1550 · Three Consecutive Odds
public class ThreeConsecutiveOdds {
    public boolean threeConsecutiveOdds(int[] arr) {
        for (int i = 0; i + 2 < arr.length; i++){
            if(odd(arr[i]) && odd(arr[i + 1]) && odd(arr[i + 2])) return true;
        }
        return false;
    }
    private boolean odd(int n){
        if (n % 2 == 1) return true;
        else return false;
    }
}
