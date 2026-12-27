package graph.unionfind;

import java.util.Arrays;

// LeetCode 685 · Redundant Connection II
public class RedundantConnectionII {
    int[] parent;
    int find(int x){
        if(parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }
    void union(int x, int y){
        parent[y] = x;
    }

    public int[] findRedundantDirectedConnection(int[][] edges) {
        int n = edges.length;
        int[] parentOfNode = new int[n + 1];
        int[] candidate1 = null;
        int[] candidate2 = null;

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            if(parentOfNode[v] == 0) parentOfNode[v] = u;
            else {
                candidate1 = new int[]{parentOfNode[v], v};
                candidate2 = edge;
            }
        }

       parent = new int[n + 1];
       for(int i = 0; i <= n; i++){
           parent[i] = i;
       }

       for(int[] edge : edges){
           if(candidate2 != null && Arrays.equals(edge, candidate2)) continue;
           int u = edge[0];
           int v = edge[1];
           int pu = find(u);
           int pv = find(v);
           if (pu == pv){
               if(candidate1 == null) return edge;
               else return candidate1;
           }
           union(pu, pv);
        }
        return candidate2;


    }
}
