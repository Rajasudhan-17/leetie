// ──────────────────────────────────────────────────
// Problem  : 151. Reverse Words in a String
// Difficulty: Medium
// Tags     : Two Pointers, String
// Link     : https://leetcode.com/problems/reverse-words-in-a-string/
// Runtime  : 8 ms (beats 40%)
// Memory   : 44212000 (beats 42%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public String reverseWords(String s) {
        String[] arr=s.trim().split("\\s+");
        StringBuilder sb=new StringBuilder();
        for(int i=arr.length-1;i>=0;i--){
            if(i!=0){
            sb.append(arr[i]+" ");
            }
            else{
            sb.append(arr[i]);
            }
        }
        return sb.toString();
        
    }
}