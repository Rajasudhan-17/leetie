// ──────────────────────────────────────────────────
// Problem  : 3. Longest Substring Without Repeating Characters
// Difficulty: Medium
// Tags     : Hash Table, String, Sliding Window
// Link     : https://leetcode.com/problems/longest-substring-without-repeating-characters/
// Runtime  : 67 ms (beats 46%)
// Memory   : 47468000 (beats 42%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        int ans=0;
        HashSet<Character> set=new HashSet<>();
        for(int right=0;right<s.length();right++){
            while(set.contains(s.charAt(right))){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            ans=Math.max(ans,right-left+1);
        }
        return ans;
    }
}