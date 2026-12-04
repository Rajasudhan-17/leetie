// ──────────────────────────────────────────────────
// Problem  : 1679. Max Number of K-Sum Pairs
// Difficulty: Medium
// Tags     : Array, Hash Table, Two Pointers, Sorting
// Link     : https://leetcode.com/problems/max-number-of-k-sum-pairs/
// Runtime  : 24 ms (beats 64%)
// Memory   : 68364000 (beats 85%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int maxOperations(int[] nums, int k) {
        int cnt=0;
        Arrays.sort(nums);
        int left=0;
        int right=nums.length-1;
        while(left<right){
            int sum=nums[left]+nums[right];
            if(sum==k){
                cnt++;
                left++;
                right--;
            }
            else if(sum<k){
                left++;
            }
            else{
                right--;
            }
        }
        return cnt;
    }
}