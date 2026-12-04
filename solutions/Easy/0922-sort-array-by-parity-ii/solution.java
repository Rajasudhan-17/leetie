// ──────────────────────────────────────────────────
// Problem  : 922. Sort Array By Parity II
// Difficulty: Easy
// Tags     : Array, Two Pointers, Sorting
// Link     : https://leetcode.com/problems/sort-array-by-parity-ii/
// Runtime  : 2 ms (beats 100%)
// Memory   : 47804000 (beats 78%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int i = 0; 
        int j = 1; 
        int n = nums.length;

        while (i < n && j < n) {

            while (i < n && nums[i] % 2 == 0) {
                i += 2;
            }
            while (j < n && nums[j] % 2 == 1) {
                j += 2;
            }
            if (i < n && j < n) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }

        return nums;
    }
}