// ──────────────────────────────────────────────────
// Problem  : 347. Top K Frequent Elements
// Difficulty: Medium
// Tags     : Array, Hash Table, Divide and Conquer, Sorting, Heap (Priority Queue), Bucket Sort, Counting, Quickselect
// Link     : https://leetcode.com/problems/top-k-frequent-elements/
// Runtime  : 17 ms (beats 28%)
// Memory   : 47148000 (beats 48%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int max = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        
        // 1. Count frequencies and find the max frequency
        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
            max = Math.max(max, map.get(i));
        }
        
        // 2. Scan down from max frequency to 1, checking all map entries each time
        int[] res = new int[k];
        int idx = 0;
        
        while (idx < k && max > 0) {
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (entry.getValue() == max) {
                    res[idx++] = entry.getKey();
                    if (idx == k) break;
                }
            }
            max--;
        }
        
        return res;
    }
}