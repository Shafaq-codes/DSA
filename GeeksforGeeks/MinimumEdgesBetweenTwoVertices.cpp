// Problem: Minimum Edges Between Two Vertices (GeeksforGeeks POTD - Nov 29)
// Link: https://www.geeksforgeeks.org/problems/minimum-number-of-edges-between-two-vertices/1
// Approach: Breadth First Search (BFS) for Shortest Path in Unweighted Graph
// Time Complexity: O(V + E)
// Space Complexity: O(V)

#include <vector>
#include <queue>

using namespace std;

class Solution {
  public:
    int minEdges(vector<vector<int>> &adj, int u, int v) {
        if (u == v) return 0;

        int n = adj.size();
        vector<bool> visited(n, false);
        queue<int> q;

        q.push(u);
        visited[u] = true;

        int edges = 0;

        while (!q.empty()) {
            int sz = q.size();

            for (int i = 0; i < sz; i++) {
                int curr = q.front();
                q.pop();

                if (curr == v) {
                    return edges;
                }

                for (int neighbor : adj[curr]) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        q.push(neighbor);
                    }
                }
            }

            edges++;
        }

        return -1;
    }
};
