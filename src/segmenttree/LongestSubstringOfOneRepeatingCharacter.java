package segmenttree;

// LeetCode 2213 · Longest Substring of One Repeating Character
public class LongestSubstringOfOneRepeatingCharacter {
    int[] preLen, sufLen, maxLen;
    char[] preChar, sufChar;

    public int[] longestRepeating(String s, String queryCharacters, int[] queryIndices) {
        int n = s.length();

        // 4 * N is the standard safe size for a Segment Tree array
        preLen = new int[4 * n];
        sufLen = new int[4 * n];
        maxLen = new int[4 * n];
        preChar = new char[4 * n];
        sufChar = new char[4 * n];

        char[] sArr = s.toCharArray();
        build(1, 0, n - 1, sArr);

        int k = queryIndices.length;
        int[] ans = new int[k];

        for (int i = 0; i < k; i++) {
            update(1, 0, n - 1, queryIndices[i], queryCharacters.charAt(i));
            // The root node (index 1) always represents the entire string [0, n-1]
            ans[i] = maxLen[1];
        }

        return ans;
    }

    private void pushUp(int node, int l, int r) {
        int left = 2 * node;
        int right = 2 * node + 1;
        int mid = l + (r - l) / 2;
        int leftSize = mid - l + 1;
        int rightSize = r - mid;

        // Prefix and Suffix characters are inherited from the respective edges
        preChar[node] = preChar[left];
        sufChar[node] = sufChar[right];

        // Merge prefix length
        preLen[node] = preLen[left];
        if (preLen[left] == leftSize && preChar[left] == preChar[right]) {
            preLen[node] += preLen[right];
        }

        // Merge suffix length
        sufLen[node] = sufLen[right];
        if (sufLen[right] == rightSize && sufChar[right] == sufChar[left]) {
            sufLen[node] += sufLen[left];
        }

        // Calculate max length inside this merged interval
        maxLen[node] = Math.max(maxLen[left], maxLen[right]);
        if (sufChar[left] == preChar[right]) {
            maxLen[node] = Math.max(maxLen[node], sufLen[left] + preLen[right]);
        }
    }

    private void build(int node, int l, int r, char[] s) {
        if (l == r) {
            preLen[node] = sufLen[node] = maxLen[node] = 1;
            preChar[node] = sufChar[node] = s[l];
            return;
        }
        int mid = l + (r - l) / 2;
        build(2 * node, l, mid, s);
        build(2 * node + 1, mid + 1, r, s);
        pushUp(node, l, r);
    }

    private void update(int node, int l, int r, int idx, char c) {
        if (l == r) {
            preChar[node] = sufChar[node] = c;
            return;
        }
        int mid = l + (r - l) / 2;
        if (idx <= mid) {
            update(2 * node, l, mid, idx, c);
        } else {
            update(2 * node + 1, mid + 1, r, idx, c);
        }
        pushUp(node, l, r);
    }
}
