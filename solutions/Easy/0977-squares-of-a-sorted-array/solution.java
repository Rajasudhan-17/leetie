// ──────────────────────────────────────────────────
// Problem  : 977. Squares of a Sorted Array
// Difficulty: Easy
// Tags     : Array, Two Pointers, Sorting
// Link     : https://leetcode.com/problems/squares-of-a-sorted-array/
// Runtime  : 2 ms (beats 44%)
// Memory   : 46736000 (beats 70%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] res=new int[nums.length];
        int left=0;
        int right=nums.length-1;
        int pt=nums.length-1;
        while(left<=right){
            int leftSquare=nums[left]*nums[left];
            int rightSquare=nums[right]*nums[right];
            if(leftSquare>rightSquare){
                res[pt]=leftSquare;
                left++;
            }
            else{
                res[pt]=rightSquare;
                right--;
            }
            pt--;
        }
        return res;
    }
}