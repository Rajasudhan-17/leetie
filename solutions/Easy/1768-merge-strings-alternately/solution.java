// ──────────────────────────────────────────────────
// Problem  : 1768. Merge Strings Alternately
// Difficulty: Easy
// Tags     : Two Pointers, String
// Link     : https://leetcode.com/problems/merge-strings-alternately/
// Runtime  : 1 ms (beats 98%)
// Memory   : 42508000 (beats 70%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb=new StringBuilder();
        int left1=0;
        int left2=0;
        int limit=Math.min(word1.length(),word2.length());
        int i=0;
        while(i<limit){
            sb.append(word1.charAt(left1++));
            sb.append(word2.charAt(left2++));
            i++;
        }
        while(left1<word1.length()){
            sb.append(word1.charAt(left1));
            left1++;
        }
        while(left2<word2.length()){
            sb.append(word2.charAt(left2));
            left2++;
        }
        return sb.toString();       
    }
}