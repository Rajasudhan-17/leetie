// ──────────────────────────────────────────────────
// Problem  : 643. Maximum Average Subarray I
// Difficulty: Easy
// Tags     : Array, Sliding Window
// Link     : https://leetcode.com/problems/maximum-average-subarray-i/
// Runtime  : 5 ms (beats 35%)
// Memory   : 69000000 (beats 78%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        double wSum=0;
        for(int i=0;i<k;i++){
            wSum+=nums[i];
        }
        double ans=wSum/k;
        for(int i=k;i<nums.length;i++){
            wSum=wSum-nums[i-k]+nums[i];
            ans=Math.max(ans,wSum/k);
        }
        return ans;
    }
}