// Problem: Count Edges in Graph (GeeksforGeeks POTD - Nov 27)
// Link: https://www.geeksforgeeks.org/problems/count-number-of-edges-in-an-undirected-graph/1
// Approach: Handshaking Lemma (Sum of degrees / 2)
// Time Complexity: O(V)
// Space Complexity: O(1)

#include <vector>

using namespace std;

class Solution {
  public:
    int countEdges(vector<vector<int>> &adj) {
        int totalDegree = 0;
        for (const auto &neighbors : adj) {
            totalDegree += neighbors.size();
        }
        return totalDegree / 2;
    }
};
