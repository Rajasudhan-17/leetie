// ──────────────────────────────────────────────────
// Problem  : 128. Longest Consecutive Sequence
// Difficulty: Medium
// Tags     : Array, Hash Table, Union-Find
// Link     : https://leetcode.com/problems/longest-consecutive-sequence/
// Runtime  : 32 ms (beats 52%)
// Memory   : 95100000 (beats 53%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;

        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int max = 0;

        for (int num : set) {
            // Only start counting if 'num' is the beginning of a sequence
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int seq = 1;

                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    seq++;
                }

                max = Math.max(max, seq);
            }
        }

        return max;
    }
}