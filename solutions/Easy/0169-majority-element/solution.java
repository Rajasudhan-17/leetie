// ──────────────────────────────────────────────────
// Problem  : 169. Majority Element
// Difficulty: Easy
// Tags     : Array, Hash Table, Divide and Conquer, Sorting, Counting, Boyer–Moore Majority Vote Algorithm
// Link     : https://leetcode.com/problems/majority-element/
// Runtime  : 15 ms (beats 31%)
// Memory   : 55400000 (beats 81%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int majorityElement(int[] nums) {
    int threshold = nums.length / 2;
    HashMap<Integer, Integer> map = new HashMap<>();
    for (int num : nums) {
        int count = map.getOrDefault(num, 0) + 1;
        if (count > threshold) {
            return num;
        }
        map.put(num, count);
    }
    return -1;
}
}