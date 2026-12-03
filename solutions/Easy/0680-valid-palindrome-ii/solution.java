// ──────────────────────────────────────────────────
// Problem  : 680. Valid Palindrome II
// Difficulty: Easy
// Tags     : Two Pointers, String, Greedy
// Link     : https://leetcode.com/problems/valid-palindrome-ii/
// Runtime  : 4 ms (beats 100%)
// Memory   : 47540000 (beats 27%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean validPalindrome(String s) {
        int left=0;
        int right=s.length()-1;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return isPalindrome(s,left+1,right) || isPalindrome(s,left,right-1);
            }
            left++;
            right--;
        }  
        return true;
    }
    private boolean isPalindrome(String s,int left,int right){
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}