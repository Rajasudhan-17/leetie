// ──────────────────────────────────────────────────
// Problem  : 283. Move Zeroes
// Difficulty: Easy
// Tags     : Array, Two Pointers
// Link     : https://leetcode.com/problems/move-zeroes/
// Runtime  : 2 ms (beats 96%)
// Memory   : 47400000 (beats 52%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public void moveZeroes(int[] nums) {
        int pt=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                nums[pt]=nums[i];
                pt++;
            }
        }
        while(pt<nums.length){
            nums[pt]=0;
            pt++;
        }
    }
}