// ──────────────────────────────────────────────────
// Problem  : 1498. Number of Subsequences That Satisfy the Given Sum Condition
// Difficulty: Medium
// Tags     : Array, Two Pointers, Binary Search, Sorting
// Link     : https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/
// Runtime  : 32 ms (beats 100%)
// Memory   : 66200000 (beats 63%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.Arrays;

class Solution {
    private static final int MOD = 1_000_000_007;

    public int numSubseq(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;

        int[] pow2 = new int[n];
        pow2[0] = 1;
        for (int i = 1; i < n; i++) {
            pow2[i] = (pow2[i - 1] * 2) % MOD;
        }

        int left = 0;
        int right = n - 1;
        long ans = 0;

        while (left <= right) {
            // Avoid int overflow when summing nums[left] and nums[right]
            if ((long) nums[left] + nums[right] > target) {
                right--;
            } else {
                ans = (ans + pow2[right - left]) % MOD;
                left++;
            }
        }

        return (int) ans;
    }
}