// ──────────────────────────────────────────────────
// Problem  : 1941. Check if All Characters Have Equal Number of Occurrences
// Difficulty: Easy
// Tags     : Hash Table, String, Counting
// Link     : https://leetcode.com/problems/check-if-all-characters-have-equal-number-of-occurrences/
// Runtime  : 8 ms (beats 39%)
// Memory   : 43212000 (beats 24%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean areOccurrencesEqual(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int freq=map.get(s.charAt(0));
        for(int i:map.values()){
            if(i!=freq) return false;
        }
        return true;
    }
}