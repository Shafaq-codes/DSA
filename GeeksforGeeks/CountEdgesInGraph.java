// Problem: Count Edges in Graph (GeeksforGeeks POTD - Nov 27)
// Link: https://www.geeksforgeeks.org/problems/count-number-of-edges-in-an-undirected-graph/1
// Approach: Handshaking Lemma (Sum of degrees / 2)
// Time Complexity: O(V)
// Space Complexity: O(1)

import java.util.ArrayList;

class Solution {
    public int countEdges(int V, ArrayList<ArrayList<Integer>> adj) {
        int totalDegree = 0;
        for (ArrayList<Integer> neighbors : adj) {
            totalDegree += neighbors.size();
        }
        return totalDegree / 2;
    }
}
