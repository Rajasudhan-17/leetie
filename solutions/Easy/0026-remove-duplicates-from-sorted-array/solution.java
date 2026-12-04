// ──────────────────────────────────────────────────
// Problem  : 26. Remove Duplicates from Sorted Array
// Difficulty: Easy
// Tags     : Array, Two Pointers
// Link     : https://leetcode.com/problems/remove-duplicates-from-sorted-array/
// Runtime  : 1 ms (beats 96%)
// Memory   : 46280000 (beats 55%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int removeDuplicates(int[] nums) {
        int pt=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]!=nums[i-1]){
                nums[pt]=nums[i];
                pt++;
            }
        }
        return pt;
    }
}