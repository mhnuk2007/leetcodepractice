package graph.mst;

public class MaximizeSpanningTreeStability {
    public static int maxStability(int n, int[][] edges, int k) {

    return 0;
    }

    public static void main(String[] args) {
        // Input: n = 3, edges = [[0,1,2,1],[1,2,3,0]], k = 1
        int n = 3;
        int[][] edges = {
                {0,1,2,1},
                {1,2,3,0}
        };
        int k = 1;

        System.out.println(maxStability(n, edges, k));

    }
}