// ──────────────────────────────────────────────────
// Problem  : 27. Remove Element
// Difficulty: Easy
// Tags     : Array, Two Pointers
// Link     : https://leetcode.com/problems/remove-element/
// Runtime  : 0 ms (beats 100%)
// Memory   : 43224000 (beats 29%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int removeElement(int[] nums, int val) {
        int pt=0;
        int res=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                nums[pt]=nums[i];
                pt++;
                
            }

        }
        return pt;
    }
}