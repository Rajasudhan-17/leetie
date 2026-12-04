// ──────────────────────────────────────────────────
// Problem  : 88. Merge Sorted Array
// Difficulty: Easy
// Tags     : Array, Two Pointers, Sorting
// Link     : https://leetcode.com/problems/merge-sorted-array/
// Runtime  : 0 ms (beats 100%)
// Memory   : 43180000 (beats 81%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;
        int p2 = n - 1;
        int pt = m + n - 1;

        while (p2 >= 0) {
            if (p1 >= 0 && nums1[p1] > nums2[p2]) {
                nums1[pt--] = nums1[p1--];
            } else {
                nums1[pt--] = nums2[p2--];
            }
        }
    }
}