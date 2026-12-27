package graph.unionfind;

import java.util.ArrayDeque;
import java.util.Queue;

// LeetCode 547 · Number of Provinces
public class NumberOfProvinces {
    private void bfs(int[][] isConnected, int city, boolean[] visited){
        visited[city] = true;
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(city);
        while (!q.isEmpty()){
            int curr = q.poll();
            for(int neighbour = 0; neighbour < isConnected.length; neighbour++){
            if(!visited[neighbour] && isConnected[curr][neighbour] == 1){
                visited[neighbour] = true;
                q.offer(neighbour);

        }
            }
            }
            }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int provinces = 0;

        for (int city = 0; city < n; city++){
            if(!visited[city]){
                provinces++;
                bfs(isConnected, city, visited);
            }
        }
        return provinces;

    }
}
