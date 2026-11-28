// Problem: 191. Number of 1 Bits (LeetCode - Easy)
// Link: https://leetcode.com/problems/number-of-1-bits/
// Approach: Brian Kernighan's Algorithm (clearing lowest set bit)
// Time Complexity: O(k) where k is the number of set bits (at most 32)
// Space Complexity: O(1)

class Solution {
    public int hammingWeight(int n) {
        int count = 0;

        // Har step me sabse right-most '1' bit clear ho jati hai
        while (n != 0) {
            n = n & (n - 1);
            count++;
        }

        return count;
    }
}
