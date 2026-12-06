// ──────────────────────────────────────────────────
// Problem  : 169. Majority Element
// Difficulty: Easy
// Tags     : Array, Hash Table, Divide and Conquer, Sorting, Counting, Boyer–Moore Majority Vote Algorithm
// Link     : https://leetcode.com/problems/majority-element/
// Runtime  : 15 ms (beats 31%)
// Memory   : 55216000 (beats 83%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(int i:nums){
            if(map.get(i)>n/2) return i;
        }
        return 0;
    }
}