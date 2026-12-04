// ──────────────────────────────────────────────────
// Problem  : 2483. Minimum Penalty for a Shop
// Difficulty: Medium
// Tags     : String, Prefix Sum
// Link     : https://leetcode.com/problems/minimum-penalty-for-a-shop/
// Runtime  : 8 ms (beats 96%)
// Memory   : 46664000 (beats 48%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int bestClosingTime(String customers) {
        int minPenalty = 0;
        int currentPenalty = 0;
        int earliestHour = 0;

        // 'i' acts as the moving boundary pointer testing closing at hour (i + 1)
        for (int i = 0; i < customers.length(); i++) {
            if (customers.charAt(i) == 'Y') {
                currentPenalty--; // Avoiding a missed customer reduces penalty
            } else {
                currentPenalty++; // Staying open with no customer increases penalty
            }

            // Strictly '<' ensures we keep the earliest hour on ties
            if (currentPenalty < minPenalty) {
                minPenalty = currentPenalty;
                earliestHour = i + 1;
            }
        }

        return earliestHour;
    }
}