// ──────────────────────────────────────────────────
// Problem  : 819. Most Common Word
// Difficulty: Easy
// Tags     : Array, Hash Table, String, Counting
// Link     : https://leetcode.com/problems/most-common-word/
// Runtime  : 18 ms (beats 32%)
// Memory   : 44564000 (beats 38%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        Set<String> bannedSet = new HashSet<>();
        for (String b : banned) {
            bannedSet.add(b.toLowerCase());
        }

        Map<String, Integer> freq = new HashMap<>();
        String[] words = paragraph.toLowerCase().replaceAll("[^a-z]", " ").split("\\s+");

        String result = "";
        int maxCount = 0;

        for (String w : words) {
            if (w.isEmpty() || bannedSet.contains(w)) {
                continue;
            }
            int count = freq.getOrDefault(w, 0) + 1;
            freq.put(w, count);
            if (count > maxCount) {
                maxCount = count;
                result = w;
            }
        }

        return result;
    }
}