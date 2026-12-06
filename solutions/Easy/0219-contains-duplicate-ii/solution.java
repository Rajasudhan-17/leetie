// ──────────────────────────────────────────────────
// Problem  : 219. Contains Duplicate II
// Difficulty: Easy
// Tags     : Array, Hash Table, Sliding Window
// Link     : https://leetcode.com/problems/contains-duplicate-ii/
// Runtime  : 30 ms (beats 84%)
// Memory   : 124388000 (beats 30%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                if(Math.abs(map.get(nums[i])-i)<=k) return true;
            }
            map.put(nums[i],i);
        }
        return false;
    }
}