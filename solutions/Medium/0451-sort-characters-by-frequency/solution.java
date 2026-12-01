// ──────────────────────────────────────────────────
// Problem  : 451. Sort Characters By Frequency
// Difficulty: Medium
// Tags     : Hash Table, String, Sorting, Heap (Priority Queue), Bucket Sort, Counting
// Link     : https://leetcode.com/problems/sort-characters-by-frequency/
// Runtime  : 35 ms (beats 10%)
// Memory   : 46740000 (beats 29%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        int maxfreq=0;
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
            maxfreq=Math.max(maxfreq,map.get(ch));
        }
        StringBuilder sb=new StringBuilder("");
        while(maxfreq!=0){
            for(Map.Entry<Character,Integer> entry:map.entrySet()){
                if(entry.getValue()==maxfreq){
                    for(int i=0;i<maxfreq;i++){
                        sb.append(entry.getKey());
                    }
                }
            }
            maxfreq--;
        }
        return sb.toString();

        
    }
}