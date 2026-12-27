package graph.traversal;

import java.util.Arrays;

// LeetCode 4015 · Weighted Sum of a Tree
public class WeightedSumOfATree {
    public long weightedSum(int[] parent, int[] nums) {
        int n = parent.length;
        // Build adjacency list using arrays.
        int[] head = new int[n];
        java.util.Arrays.fill(head, -1);
        int[] next = new int[n];
        for (int node = 1; node < n; node++) {
            int p = parent[node];
            next[node] = head[p];
            head[p] = node;
        }
        // BFS
        int[] depth = new int[n];
        int[] queue = new int[n];
        int front = 0;
        int back = 0;
        queue[back++] = 0;
        depth[0] = 1;
        int height = 1;
        while (front < back) {
            int node = queue[front++];
            for (int child = head[node]; child != -1; child = next[child]) {
                depth[child] = depth[node] + 1;
                height = Math.max(height, depth[child]);
                queue[back++] = child;
            }
        }
        long answer = 0;
        for (int i = 0; i < n; i++) {
            answer += (long) nums[i] * (height - depth[i] + 1);
        }
        return answer;

    }
}
