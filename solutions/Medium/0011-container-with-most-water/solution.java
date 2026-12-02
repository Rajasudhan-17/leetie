// ──────────────────────────────────────────────────
// Problem  : 11. Container With Most Water
// Difficulty: Medium
// Tags     : Array, Two Pointers, Greedy
// Link     : https://leetcode.com/problems/container-with-most-water/
// Runtime  : 5 ms (beats 84%)
// Memory   : 76804000 (beats 61%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int left=0;
        int right=n-1;
        int maxArea=0;
        while(left<right){
            int width=right-left;
            int minHeight=Math.min(height[left],height[right]);
            maxArea=Math.max(maxArea,width*minHeight);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return maxArea;
    }
}