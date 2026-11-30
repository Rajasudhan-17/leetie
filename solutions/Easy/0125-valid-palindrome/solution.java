// ──────────────────────────────────────────────────
// Problem  : 125. Valid Palindrome
// Difficulty: Easy
// Tags     : Two Pointers, String
// Link     : https://leetcode.com/problems/valid-palindrome/
// Runtime  : 7 ms (beats 34%)
// Memory   : 44008000 (beats 61%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean isPalindrome(String str) {
        String s=str.toLowerCase();
        System.out.println(s);
        int left=0;
        int right=s.length()-1;
        while(left<right){
            while(left<right && !Character.isLetterOrDigit(s.charAt(left))) left++;
            while(left<right && !Character.isLetterOrDigit(s.charAt(right))) right--;
            if(s.charAt(left)!=s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}