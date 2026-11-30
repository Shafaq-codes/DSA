// Problem: Count Paths Between Two Vertices (GeeksforGeeks POTD - Nov 30)
// Link: https://www.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1
// Approach: Memoized DFS / Dynamic Programming on DAG
// Time Complexity: O(V + E)
// Space Complexity: O(V) for DP memo table and recursion call stack

import java.util.ArrayList;
import java.util.Arrays;

class Solution {
    private static final int MOD = 1000000007;

    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return dfs(u, v, adj, dp);
    }

    private int dfs(int curr, int target, ArrayList<ArrayList<Integer>> adj, int[] dp) {
        if (curr == target) {
            return 1;
        }

        if (dp[curr] != -1) {
            return dp[curr];
        }

        int totalPaths = 0;
        for (int neighbor : adj.get(curr)) {
            totalPaths = (totalPaths + dfs(neighbor, target, adj, dp)) % MOD;
        }

        return dp[curr] = totalPaths;
    }
}
