// ──────────────────────────────────────────────────
// Problem  : 1652. Defuse the Bomb
// Difficulty: Easy
// Tags     : Array, Sliding Window
// Link     : https://leetcode.com/problems/defuse-the-bomb/
// Runtime  : 0 ms (beats 100%)
// Memory   : 42892000 (beats 97%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int[] decrypt(int[] code, int k) {
        int n = code.length;
        int[] result = new int[n];

        if (k == 0) {
            return result;
        }

        int start = 1;
        int end = k;
        if (k < 0) {
            start = n - Math.abs(k);
            end = n - 1;
        }

        int windowSum = 0;
        for (int i = start; i <= end; i++) {
            windowSum += code[i % n];
        }

        for (int i = 0; i < n; i++) {
            result[i] = windowSum;

            windowSum -= code[start % n];
            start++;
            end++;
            windowSum += code[end % n];
        }

        return result;
    }
}