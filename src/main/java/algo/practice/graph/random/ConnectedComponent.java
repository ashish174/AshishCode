package algo.practice.graph.random;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class ConnectedComponent {
    public int countComponents(int n, int[][] edges) {
        if (n == 0 || edges == null || edges.length == 0) {
            return n;
        }

        List<List<Integer>> graph = new ArrayList<>(n);
        for (int node = 0; node < n; node++) {
            graph.add(new ArrayList<>());
        }

        // Store each undirected edge in both directions.
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        int components = 0;

        for (int node = 0; node < n; node++) {
            if (!visited[node]) {
                components++;
                bfs(node, graph, visited);
            }
        }

        return components;
    }

    private void bfs(int start, List<List<Integer>> graph, boolean[] visited) {
        Queue<Integer> queue = new ArrayDeque<>();
        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int node = queue.remove();

            for (int neighbor : graph.get(node)) {
                if (!visited[neighbor]) {
                    // Mark on enqueue so each node enters the queue once.
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
    }
}
