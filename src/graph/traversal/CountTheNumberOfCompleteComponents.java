package graph.traversal;

import java.util.HashMap;

// LeetCode 2685 · Count the Number of Complete Components
public class CountTheNumberOfCompleteComponents {
    int[] parent;
    int[] size;

    int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }

    void union(int x, int y) {
        int px = find(x);
        int py = find(y);
        if (px == py) return;
        if (size[px] > size[py]) {
            parent[py] = px;
            size[px] += size[py];
        } else {
            parent[px] = py;
            size[py] += size[px];
        }
    }

    public int countCompleteComponents(int n, int[][] edges) {
        parent = new int[n];
        size = new int[n];
        HashMap<Integer, Integer> edgeMap = new HashMap<>();

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Pass 1: union everything first
        for (int[] edge : edges) {
            union(edge[0], edge[1]);
        }

        // Pass 2: count edges per FINAL root, after all unions are settled
        for (int[] edge : edges) {
            int key = find(edge[0]);
            edgeMap.merge(key, 1, Integer::sum);
        }

        int result = 0;
        for (int i = 0; i < n; i++) {
            if (find(i) == i) {
                int v = size[i];
                int e = edgeMap.getOrDefault(i, 0);
                if (v * (v - 1) / 2 == e) result++;
            }
        }
        return result;
    }
}
