// ──────────────────────────────────────────────────
// Problem  : 16. 3Sum Closest
// Difficulty: Medium
// Tags     : Array, Two Pointers, Sorting
// Link     : https://leetcode.com/problems/3sum-closest/
// Runtime  : 18 ms (beats 53%)
// Memory   : 45320000 (beats 26%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int res = nums[0] + nums[1] + nums[2];
        for(int i=0;i<nums.length-2;i++){
            int left=i+1;
            int right=nums.length-1;
            while(left<right){
                int curr=nums[i]+nums[left]+nums[right];
                if(Math.abs(curr-target)<Math.abs(res-target)){
                    res=curr;
                }
                if(curr==target){
                    return curr;
                }
                else if(curr<target) left++;
                else right--;
            }
        }
        return res;
    }
}