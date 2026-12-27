// ──────────────────────────────────────────────────
// Problem  : 209. Minimum Size Subarray Sum
// Difficulty: Medium
// Tags     : Array, Binary Search, Sliding Window, Prefix Sum
// Link     : https://leetcode.com/problems/minimum-size-subarray-sum/
// Runtime  : 1 ms (beats 100%)
// Memory   : 68944000 (beats 13%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int best=Integer.MAX_VALUE;
        int sum=0;
        int left=0;
        for(int right=0;right<nums.length;right++){
            sum+=nums[right];
            while(sum>=target){
                best=Math.min(best,right-left+1);
                sum-=nums[left];
                left++;
            }
        }
        if(best==Integer.MAX_VALUE){
            return 0;
        }
        return best;
    }
}