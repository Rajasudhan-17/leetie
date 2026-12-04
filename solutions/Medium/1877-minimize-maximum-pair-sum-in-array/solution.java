// ──────────────────────────────────────────────────
// Problem  : 1877. Minimize Maximum Pair Sum in Array
// Difficulty: Medium
// Tags     : Array, Two Pointers, Greedy, Sorting
// Link     : https://leetcode.com/problems/minimize-maximum-pair-sum-in-array/
// Runtime  : 57 ms (beats 95%)
// Memory   : 96184000 (beats 93%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int left=0;
        int right=nums.length-1;
        int res=0;
        while(left<right){
            int sum=nums[left]+nums[right];
            res=Math.max(res,sum);
            left++;
            right--;
        }        
        return res;
    }
}