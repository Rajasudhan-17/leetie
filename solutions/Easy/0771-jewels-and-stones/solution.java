// ──────────────────────────────────────────────────
// Problem  : 771. Jewels and Stones
// Difficulty: Easy
// Tags     : Hash Table, String
// Link     : https://leetcode.com/problems/jewels-and-stones/
// Runtime  : 2 ms (beats 17%)
// Memory   : 42784000 (beats 44%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int res=0;
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:stones.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<jewels.length();i++){
            if(map.containsKey(jewels.charAt(i))){
                res+=map.getOrDefault(jewels.charAt(i),0);
            }
        }
        return res;
    }
}