// ──────────────────────────────────────────────────
// Problem  : 125. Valid Palindrome
// Difficulty: Easy
// Tags     : Two Pointers, String
// Link     : https://leetcode.com/problems/valid-palindrome/
// Runtime  : 3 ms (beats 88%)
// Memory   : 43612000 (beats 86%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean isPalindrome(String s) {
        String str=s.toLowerCase();
        int left=0;
        int right=s.length()-1;
        while(left<right){
            while(left<right && !Character.isLetterOrDigit(s.charAt(left))) left++;
            while(left<right && !Character.isLetterOrDigit(s.charAt(right))) right--;
            if(str.charAt(left)!=str.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}