// ──────────────────────────────────────────────────
// Problem  : 349. Intersection of Two Arrays
// Difficulty: Easy
// Tags     : Array, Hash Table, Two Pointers, Binary Search, Sorting
// Link     : https://leetcode.com/problems/intersection-of-two-arrays/
// Runtime  : 7 ms (beats 15%)
// Memory   : 44380000 (beats 76%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        List<Integer> list = new ArrayList<>();
        int pt1 = 0;
        int pt2 = 0;

        while (pt1 < nums1.length && pt2 < nums2.length) {
            if (nums1[pt1] == nums2[pt2]) {
                int matched = nums1[pt1];
                list.add(matched);

                while (pt1 < nums1.length && nums1[pt1] == matched) {
                    pt1++;
                }
                while (pt2 < nums2.length && nums2[pt2] == matched) {
                    pt2++;
                }
            } else if (nums1[pt1] < nums2[pt2]) {
                pt1++;
            } else {
                pt2++;
            }
        }

        int[] arr = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i);
        }
        return arr;
    }
}