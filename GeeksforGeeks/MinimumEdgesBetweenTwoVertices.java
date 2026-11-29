// Problem: Minimum Edges Between Two Vertices (GeeksforGeeks POTD - Nov 29)
// Link: https://www.geeksforgeeks.org/problems/minimum-number-of-edges-between-two-vertices/1
// Approach: Breadth First Search (BFS) for Shortest Path in Unweighted Graph
// Time Complexity: O(V + E)
// Space Complexity: O(V) for visited array and BFS queue

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        if (u == v) return 0;

        int n = adj.size();
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();

        queue.add(u);
        visited[u] = true;

        int edges = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int curr = queue.poll();

                if (curr == v) {
                    return edges;
                }

                for (int neighbor : adj.get(curr)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.add(neighbor);
                    }
                }
            }

            edges++;
        }

        return -1; // Path nahi mila
    }
}
