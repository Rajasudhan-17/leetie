// ──────────────────────────────────────────────────
// Problem  : 290. Word Pattern
// Difficulty: Easy
// Tags     : Hash Table, String
// Link     : https://leetcode.com/problems/word-pattern/
// Runtime  : 1 ms (beats 92%)
// Memory   : 41872000 (beats 97%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean wordPattern(String pattern, String s) {
        int n = pattern.length();
        String[] arr = s.split(" ");
        if (n != arr.length) return false;
        HashMap<Character, String> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            char c = pattern.charAt(i);
            String word = arr[i];
            if (map.containsKey(c)) {
                if (!map.get(c).equals(word)) {
                    return false;
                }
            } else {
                if (map.containsValue(word)) {
                    return false;
                }
                map.put(c, word);
            }
        }

        return true;
    }
}