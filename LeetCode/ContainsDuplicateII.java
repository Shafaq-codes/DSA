// Problem: 219. Contains Duplicate II (LeetCode - Easy)
// Link: https://leetcode.com/problems/contains-duplicate-ii/
// Approach: Sliding Window using HashSet (maintain window of size k)
// Time Complexity: O(n)
// Space Complexity: O(min(n, k))

import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            // Agar k distance ke window me duplicate mil gaya
            if (set.contains(nums[i])) {
                return true;
            }

            set.add(nums[i]);

            // Window size k se bada na ho, isliye purana element slide out karo
            if (set.size() > k) {
                set.remove(nums[i - k]);
            }
        }

        return false;
    }
}
