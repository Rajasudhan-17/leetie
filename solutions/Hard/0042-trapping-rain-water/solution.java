// ──────────────────────────────────────────────────
// Problem  : 42. Trapping Rain Water
// Difficulty: Hard
// Tags     : Array, Two Pointers, Dynamic Programming, Stack, Monotonic Stack
// Link     : https://leetcode.com/problems/trapping-rain-water/
// Runtime  : 1 ms (beats 89%)
// Memory   : 47316000 (beats 56%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int trap(int[] height) {
        int left=0;
        int right=height.length-1;
        int leftMax=0;
        int rightMax=0;
        int water=0;
        while(left<right){
            if(height[left]<height[right]){
                if(height[left]>leftMax){
                    leftMax=height[left];
                }
                else{
                    water+=leftMax-height[left];
                }
                left++;
            }
            else{
                if(height[right]>rightMax){
                    rightMax=height[right];
                }
                else{
                    water+=rightMax-height[right];
                }
                right--;
            }
        }
        return water;
    }
}