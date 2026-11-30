// Problem: Count Paths Between Two Vertices (GeeksforGeeks POTD - Nov 30)
// Link: https://www.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1
// Approach: Memoized DFS / Dynamic Programming on DAG
// Time Complexity: O(V + E)
// Space Complexity: O(V)

#include <vector>

using namespace std;

class Solution {
    const int MOD = 1000000007;

  public:
    int countPaths(vector<vector<int>> &adj, int u, int v) {
        int n = adj.size();
        vector<int> dp(n, -1);
        return dfs(u, v, adj, dp);
    }

  private:
    int dfs(int curr, int target, vector<vector<int>> &adj, vector<int> &dp) {
        if (curr == target) return 1;
        if (dp[curr] != -1) return dp[curr];

        int paths = 0;
        for (int neighbor : adj[curr]) {
            paths = (paths + dfs(neighbor, target, adj, dp)) % MOD;
        }

        return dp[curr] = paths;
    }
};
