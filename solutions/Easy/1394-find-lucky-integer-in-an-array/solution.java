// ──────────────────────────────────────────────────
// Problem  : 1394. Find Lucky Integer in an Array
// Difficulty: Easy
// Tags     : Array, Hash Table, Counting
// Link     : https://leetcode.com/problems/find-lucky-integer-in-an-array/
// Runtime  : 8 ms (beats 17%)
// Memory   : 44828000 (beats 45%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int findLucky(int[] arr) {
        int lucky=-1;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i:arr){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue().equals(entry.getKey())){
                lucky=Math.max(lucky,entry.getValue());
            }
        }
        return lucky;
    }
}