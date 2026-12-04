// ──────────────────────────────────────────────────
// Problem  : 826. Most Profit Assigning Work
// Difficulty: Medium
// Tags     : Array, Two Pointers, Binary Search, Greedy, Sorting
// Link     : https://leetcode.com/problems/most-profit-assigning-work/
// Runtime  : 22 ms (beats 82%)
// Memory   : 48008000 (beats 32%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.Arrays;

class Solution {
    public int maxProfitAssignment(int[] difficulty, int[] profit, int[] worker) {
        int n = difficulty.length;
        int[][] jobs = new int[n][2];
        
        for (int i = 0; i < n; i++) {
            jobs[i][0] = difficulty[i];
            jobs[i][1] = profit[i];
        }
        
        Arrays.sort(jobs, (a, b) -> Integer.compare(a[0], b[0]));
        Arrays.sort(worker);
        
        int totalProfit = 0;
        int maxProfit = 0;
        int jobIndex = 0;
        
        for (int ability : worker) {
            while (jobIndex < n && jobs[jobIndex][0] <= ability) {
                maxProfit = Math.max(maxProfit, jobs[jobIndex][1]);
                jobIndex++;
            }
            totalProfit += maxProfit;
        }
        
        return totalProfit;
    }
}