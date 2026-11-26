// Problem: 69. Sqrt(x) (LeetCode - Easy)
// Link: https://leetcode.com/problems/sqrtx/
// Approach: Binary Search on Answer (with overflow prevention)
// Time Complexity: O(log x)
// Space Complexity: O(1)

class Solution {
    public int mySqrt(int x) {
        if (x == 0 || x == 1) return x;

        int left = 1, right = x / 2;
        int ans = 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Overflow se bachne ke liye long cast ya mid <= x / mid use karte hain
            if ((long) mid * mid <= x) {
                ans = mid;
                left = mid + 1; // Bada square root check karne ke liye right half me jao
            } else {
                right = mid - 1;
            }
        }

        return ans;
    }
}
