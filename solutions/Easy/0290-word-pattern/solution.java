// ──────────────────────────────────────────────────
// Problem  : 290. Word Pattern
// Difficulty: Easy
// Tags     : Hash Table, String
// Link     : https://leetcode.com/problems/word-pattern/
// Runtime  : 0 ms (beats 100%)
// Memory   : 42616000 (beats 17%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words=s.trim().split(" ");
        if(pattern.length()!=words.length) return false;
        HashMap<Character,String> map=new HashMap<>();
        for(int i=0;i<pattern.length();i++){
            if(map.containsKey(pattern.charAt(i))){
                if(!words[i].equals(map.get(pattern.charAt(i)))){
                    return false;
                }
                }
                else{
                    if(map.containsValue(words[i])){
                        return false;
                    }
                    map.put(pattern.charAt(i),words[i]);
            }
        }
        return true;
    }
}