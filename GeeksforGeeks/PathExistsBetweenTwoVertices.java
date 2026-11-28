// Problem: Path Exists Between Two Vertices (GeeksforGeeks POTD - Nov 28)
// Link: https://www.geeksforgeeks.org/problems/path-exists/1
// Approach: BFS Traversal from source vertex u to target vertex v
// Time Complexity: O(V + E)
// Space Complexity: O(V) for visited array & queue

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public boolean checkPath(int V, ArrayList<ArrayList<Integer>> adj, int u, int v) {
        if (u == v) return true;

        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();

        queue.add(u);
        visited[u] = true;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            if (curr == v) return true;

            for (int neighbor : adj.get(curr)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }

        return false;
    }
}
