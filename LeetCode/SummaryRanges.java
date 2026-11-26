// Problem: 228. Summary Ranges (LeetCode - Easy)
// Link: https://leetcode.com/problems/summary-ranges/
// Approach: Two Pointers / Linear Scan (Interval Formation)
// Time Complexity: O(n)
// Space Complexity: O(1) auxiliary space

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        if (nums == null || nums.length == 0) return result;

        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int start = nums[i];

            // Jab tak agla element consecutive (nums[i] + 1) hai, aage badho
            while (i + 1 < n && nums[i + 1] == nums[i] + 1) {
                i++;
            }

            // Agar single element ka range hai
            if (start == nums[i]) {
                result.add(String.valueOf(start));
            } else {
                result.add(start + "->" + nums[i]);
            }
        }

        return result;
    }
}
