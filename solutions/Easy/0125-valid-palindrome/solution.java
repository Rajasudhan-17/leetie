// ──────────────────────────────────────────────────
// Problem  : 125. Valid Palindrome
// Difficulty: Easy
// Tags     : Two Pointers, String
// Link     : https://leetcode.com/problems/valid-palindrome/
// Runtime  : 0 ms (beats 0%)
// Memory   : 42092000 (beats 0%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean isPalindrome(String s) {
        int left=0;
        int right=s.length()-1;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}