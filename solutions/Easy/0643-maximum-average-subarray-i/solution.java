// ──────────────────────────────────────────────────
// Problem  : 643. Maximum Average Subarray I
// Difficulty: Easy
// Tags     : Array, Sliding Window
// Link     : https://leetcode.com/problems/maximum-average-subarray-i/
// Runtime  : 0 ms (beats 0%)
// Memory   : 44788000 (beats 0%)
// Language : java
// Copyright: (c) 2027 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double avg=Integer.MIN_VALUE;
        int left=0;
        double sum=0;
        for(int right=0;right<nums.length;right++){
            sum+=nums[right];
            if(right-left+1>k){
                sum-=nums[left];
                left++;
            }
            if(right-left+1==k){
                avg=Math.max(avg,sum/k);
            }
        }
        return avg;
        
    }
}