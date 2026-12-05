// ──────────────────────────────────────────────────
// Problem  : 11. Container With Most Water
// Difficulty: Medium
// Tags     : Array, Two Pointers, Greedy
// Link     : https://leetcode.com/problems/container-with-most-water/
// Runtime  : 5 ms (beats 84%)
// Memory   : 76756000 (beats 73%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int maxArea(int[] height) {
        int left=0;
        int right=height.length-1;
        int water=0;
        while(left<right){
            int width=right-left;
            int min=Math.min(height[left],height[right]);
            water=Math.max(water,width*min);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return water;
    }
}