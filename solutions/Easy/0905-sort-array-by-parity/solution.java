// ──────────────────────────────────────────────────
// Problem  : 905. Sort Array By Parity
// Difficulty: Easy
// Tags     : Array, Two Pointers, Sorting
// Link     : https://leetcode.com/problems/sort-array-by-parity/
// Runtime  : 1 ms (beats 85%)
// Memory   : 46464000 (beats 47%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int[] res=new int[nums.length];
        int start=0;
        int end=nums.length-1;
        for(int i:nums){
            if(i%2==0){
                res[start++]=i;
            }
            else{
                res[end--]=i;
            }
        }
        return res;
    }
}