package segmenttree;

import java.util.Arrays;

// LeetCode 3525 · Find X Value of Array II
public class FindXValueOfArrayII {
    private int k;
    private int n;
    private int[][] cntTree;
    private int[] prodTree;

    public int[] resultArray(int[] nums, int k, int[][] queries) {
        this.k = k;
        this.n = nums.length;
        this.cntTree = new int[4 * n][k * k];
        this.prodTree = new int[4 * n];

        build(1, 0, n - 1, nums);

        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int index = queries[i][0];
            int value = queries[i][1];
            int start = queries[i][2];
            int x = queries[i][3];

            update(1, 0, n - 1, index, value);

            int[] qCnt = new int[k * k];
            int[] qProd = new int[]{1};
            boolean[] hasResult = new boolean[]{false};
            query(1, 0, n - 1, start, n - 1, qCnt, qProd, hasResult);

            int enter = 1 % k;
            result[i] = hasResult[0] ? qCnt[enter * k + x] : 0;
        }

        return result;
    }

    private void setLeaf(int node, int value) {
        int val = value % k;
        int[] cnt = cntTree[node];
        java.util.Arrays.fill(cnt, 0);
        for (int r = 0; r < k; r++) {
            int out = (r * val) % k;
            cnt[r * k + out] = 1;
        }
        prodTree[node] = val;
    }

    private void mergeInto(int node, int leftNode, int rightNode) {
        int[] cntL = cntTree[leftNode];
        int[] cntR = cntTree[rightNode];
        int prodL = prodTree[leftNode];
        int prodR = prodTree[rightNode];
        int[] cnt = cntTree[node];

        for (int r = 0; r < k; r++) {
            int entryR = (r * prodL) % k;
            for (int x = 0; x < k; x++) {
                cnt[r * k + x] = cntL[r * k + x] + cntR[entryR * k + x];
            }
        }
        prodTree[node] = (prodL * prodR) % k;
    }

    private void build(int node, int l, int r, int[] nums) {
        if (l == r) {
            setLeaf(node, nums[l]);
            return;
        }
        int mid = (l + r) / 2;
        build(2 * node, l, mid, nums);
        build(2 * node + 1, mid + 1, r, nums);
        mergeInto(node, 2 * node, 2 * node + 1);
    }

    private void update(int node, int l, int r, int idx, int value) {
        if (l == r) {
            setLeaf(node, value);
            return;
        }
        int mid = (l + r) / 2;
        if (idx <= mid) {
            update(2 * node, l, mid, idx, value);
        } else {
            update(2 * node + 1, mid + 1, r, idx, value);
        }
        mergeInto(node, 2 * node, 2 * node + 1);
    }

    private void query(int node, int l, int r, int ql, int qr, int[] qCnt, int[] qProd, boolean[] hasResult) {
        if (qr < l || r < ql) return;
        if (ql <= l && r <= qr) {
            combineSegment(qCnt, qProd, hasResult, cntTree[node], prodTree[node]);
            return;
        }
        int mid = (l + r) / 2;
        query(2 * node, l, mid, ql, qr, qCnt, qProd, hasResult);
        query(2 * node + 1, mid + 1, r, ql, qr, qCnt, qProd, hasResult);
    }

    private void combineSegment(int[] qCnt, int[] qProd, boolean[] hasResult, int[] segCnt, int segProd) {
        if (!hasResult[0]) {
            System.arraycopy(segCnt, 0, qCnt, 0, k * k);
            qProd[0] = segProd;
            hasResult[0] = true;
            return;
        }

        int[] newCnt = new int[k * k];
        int prevProd = qProd[0];
        for (int r = 0; r < k; r++) {
            int entrySeg = (r * prevProd) % k;
            for (int x = 0; x < k; x++) {
                newCnt[r * k + x] = qCnt[r * k + x] + segCnt[entrySeg * k + x];
            }
        }
        System.arraycopy(newCnt, 0, qCnt, 0, k * k);
        qProd[0] = (prevProd * segProd) % k;
    }
}
