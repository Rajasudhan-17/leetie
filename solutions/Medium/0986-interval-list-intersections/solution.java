// ──────────────────────────────────────────────────
// Problem  : 986. Interval List Intersections
// Difficulty: Medium
// Tags     : Array, Two Pointers, Sweep Line
// Link     : https://leetcode.com/problems/interval-list-intersections/
// Runtime  : 4 ms (beats 72%)
// Memory   : 46948000 (beats 47%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<int[]> result = new ArrayList<>();
        int i = 0;
        int j = 0;

        while (i < firstList.length && j < secondList.length) {
            // Find the potential intersection bounds
            int start = Math.max(firstList[i][0], secondList[j][0]);
            int end = Math.min(firstList[i][1], secondList[j][1]);

            // If start <= end, the intervals overlap
            if (start <= end) {
                result.add(new int[]{start, end});
            }

            // Advance the pointer whose interval ends first
            if (firstList[i][1] < secondList[j][1]) {
                i++;
            } else {
                j++;
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}