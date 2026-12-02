// ──────────────────────────────────────────────────
// Problem  : 977. Squares of a Sorted Array
// Difficulty: Easy
// Tags     : Array, Two Pointers, Sorting
// Link     : https://leetcode.com/problems/squares-of-a-sorted-array/
// Runtime  : 1 ms (beats 100%)
// Memory   : 46744000 (beats 74%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int[] sortedSquares(int[] nums) {
        int n=nums.length;
        int[] res=new int[n];
        int left=0;
        int right=n-1;
        int pos=n-1;
        while(left<=right){
            int leftSquare=nums[left]*nums[left];
            int rightSquare=nums[right]*nums[right];
            if(leftSquare>rightSquare){
                res[pos--]=leftSquare;
                left++;
            }
            else{
                res[pos--]=rightSquare;
                right--;
            }
        }
        return res;
    }
}