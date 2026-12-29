// ──────────────────────────────────────────────────
// Problem  : 813. Largest Sum of Averages
// Difficulty: Medium
// Tags     : Array, Dynamic Programming, Prefix Sum
// Link     : https://leetcode.com/problems/largest-sum-of-averages/
// Runtime  : 8 ms (beats 60%)
// Memory   : 45404000 (beats 45%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public double largestSumOfAverages(int[] nums, int k) {
        int n = nums.length;
        double[] prefix = new double[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        double[][] dp = new double[n + 1][k + 1];
        for (int i = 1; i <= n; i++) {
            dp[i][1] = prefix[i] / i;
        }

        for (int parts = 2; parts <= k; parts++) {
            for (int i = parts; i <= n; i++) {
                for (int prev = parts - 1; prev < i; prev++) {
                    double avg = (prefix[i] - prefix[prev]) / (i - prev);
                    dp[i][parts] = Math.max(dp[i][parts], dp[prev][parts - 1] + avg);
                }
            }
        }

        return dp[n][k];
    }
}