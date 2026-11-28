// Problem: Path Exists Between Two Vertices (GeeksforGeeks POTD - Nov 28)
// Link: https://www.geeksforgeeks.org/problems/path-exists/1
// Approach: BFS Traversal from source vertex u to target vertex v
// Time Complexity: O(V + E)
// Space Complexity: O(V) for visited array & queue

#include <vector>
#include <queue>

using namespace std;

class Solution {
  public:
    bool checkPath(vector<vector<int>> &adj, int u, int v) {
        if (u == v) return true;

        int n = adj.size();
        vector<bool> visited(n, false);
        queue<int> q;

        q.push(u);
        visited[u] = true;

        while (!q.empty()) {
            int curr = q.front();
            q.pop();

            if (curr == v) return true;

            for (int neighbor : adj[curr]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.push(neighbor);
                }
            }
        }

        return false;
    }
};
