package strings.greedy;

// LeetCode 3014 · Minimum Number of Pushes to Type Word I
public class MinimumNumberOfPushesToTypeWordI {
    public int minimumPushes(String word) {
        int pushes = 0;
        for(int i = 0; i < word.length(); i++){
            pushes += i / 8 + 1;
        }
        return pushes;
    }
}
