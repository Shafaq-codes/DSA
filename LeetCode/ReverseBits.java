// Problem: 190. Reverse Bits (LeetCode - Easy)
// Link: https://leetcode.com/problems/reverse-bits/
// Approach: Bit Manipulation (Shift and Mask across 32 bits)
// Time Complexity: O(1) - exactly 32 iterations
// Space Complexity: O(1)

class Solution {
    // Treat n as an unsigned value
    public int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            result = (result << 1) | (n & 1);
            n >>>= 1; // Unsigned right shift
        }
        return result;
    }
}
