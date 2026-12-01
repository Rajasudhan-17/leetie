// ──────────────────────────────────────────────────
// Problem  : 3005. Count Elements With Maximum Frequency
// Difficulty: Easy
// Tags     : Array, Hash Table, Counting
// Link     : https://leetcode.com/problems/count-elements-with-maximum-frequency/
// Runtime  : 2 ms (beats 74%)
// Memory   : 43544000 (beats 65%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int maxFreq=0;
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
            maxFreq=Math.max(maxFreq,map.get(i));
        }
        int res=0;
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue()==maxFreq) res+=maxFreq;
        }
        return res;
    }
}