package graph.shortestpath;

import java.util.Arrays;

// LeetCode 3620 · Network Recovery Pathways
public class NetworkRecoveryPathways {
    public int findMaxPathScore(int[][] edges, boolean[] online, long k) {
        int n = online.length;
        int m = edges.length;

        if (m == 0) return -1;

        int[] head = new int[n];
        Arrays.fill(head, -1);
        int[] nextEdge = new int[m];
        int[] toNode = new int[m];
        int[] edgeCost = new int[m];
        int[] indegree = new int[n];

        for (int i = 0; i < m; i++) {
            int u = edges[i][0], v = edges[i][1], c = edges[i][2];
            toNode[i] = v;
            edgeCost[i] = c;
            nextEdge[i] = head[u];
            head[u] = i;
            indegree[v]++;
        }

        int[] topoOrder = new int[n];
        int[] queue = new int[n];
        int qHead = 0, qTail = 0;
        int[] inDegCopy = indegree.clone();

        for (int i = 0; i < n; i++) {
            if (inDegCopy[i] == 0) queue[qTail++] = i;
        }

        int topoIdx = 0;
        while (qHead < qTail) {
            int node = queue[qHead++];
            topoOrder[topoIdx++] = node;
            for (int e = head[node]; e != -1; e = nextEdge[e]) {
                int v = toNode[e];
                inDegCopy[v]--;
                if (inDegCopy[v] == 0) {
                    queue[qTail++] = v;
                }
            }
        }

        int[] costs = new int[m];
        for (int i = 0; i < m; i++) costs[i] = edges[i][2];
        Arrays.sort(costs);
        int distinctCount = 0;
        for (int i = 0; i < m; i++) {
            if (i == 0 || costs[i] != costs[i - 1]) {
                costs[distinctCount++] = costs[i];
            }
        }

        int lo = 0, hi = distinctCount - 1;
        int result = -1;

        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            int threshold = costs[mid];
            long minCost = minCostPath(threshold, n, topoOrder, head, nextEdge, toNode, edgeCost, online);
            if (minCost <= k) {
                result = threshold;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        return result;
    }

    private long minCostPath(int threshold, int n, int[] topoOrder, int[] head, int[] nextEdge,
                              int[] toNode, int[] edgeCost, boolean[] online) {
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[0] = 0;
        int target = n - 1;

        for (int idx = 0; idx < n; idx++) {
            int node = topoOrder[idx];
            if (dist[node] == Long.MAX_VALUE) continue;
            if (node != 0 && node != target && !online[node]) continue;

            for (int e = head[node]; e != -1; e = nextEdge[e]) {
                int v = toNode[e];
                int cost = edgeCost[e];
                if (cost < threshold) continue;
                if (v != target && !online[v]) continue;

                long newDist = dist[node] + cost;
                if (newDist < dist[v]) {
                    dist[v] = newDist;
                }
            }
        }

        return dist[target];
    }
}
