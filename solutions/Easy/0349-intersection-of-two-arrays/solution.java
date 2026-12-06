// ──────────────────────────────────────────────────
// Problem  : 349. Intersection of Two Arrays
// Difficulty: Easy
// Tags     : Array, Hash Table, Two Pointers, Binary Search, Sorting
// Link     : https://leetcode.com/problems/intersection-of-two-arrays/
// Runtime  : 3 ms (beats 63%)
// Memory   : 44080000 (beats 94%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Map<Integer, Boolean> seen = new HashMap<>();
        List<Integer> resultList = new ArrayList<>();

        // Record every unique number from nums1
        for (int num : nums1) {
            seen.put(num, true);
        }

        // Check nums2 against the map and mark as false once added to avoid duplicates
        for (int num : nums2) {
            if (seen.getOrDefault(num, false)) {
                resultList.add(num);
                seen.put(num, false); 
            }
        }

        // Convert List<Integer> to int[]
        int[] result = new int[resultList.size()];
        for (int i = 0; i < resultList.size(); i++) {
            result[i] = resultList.get(i);
        }

        return result;
    }
}