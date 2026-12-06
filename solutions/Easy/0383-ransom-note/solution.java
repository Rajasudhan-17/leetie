// ──────────────────────────────────────────────────
// Problem  : 383. Ransom Note
// Difficulty: Easy
// Tags     : Hash Table, String, Counting
// Link     : https://leetcode.com/problems/ransom-note/
// Runtime  : 19 ms (beats 23%)
// Memory   : 46708000 (beats 20%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character,Integer> map1=new HashMap<>();
        HashMap<Character,Integer> map2=new HashMap<>();
        for(int i=0;i<ransomNote.length();i++){
            char ch=ransomNote.charAt(i);
            map1.put(ch,map1.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<magazine.length();i++){
            char ch=magazine.charAt(i);
            map2.put(ch,map2.getOrDefault(ch,0)+1);
        }
        for(Map.Entry<Character,Integer> entry:map1.entrySet()){
            if(entry.getValue()>map2.getOrDefault(entry.getKey(),0)){
                return false;
            }
        }
        return true;
    }
}