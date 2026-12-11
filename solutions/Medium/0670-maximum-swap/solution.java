// ──────────────────────────────────────────────────
// Problem  : 670. Maximum Swap
// Difficulty: Medium
// Tags     : Math, Greedy
// Link     : https://leetcode.com/problems/maximum-swap/
// Runtime  : 1 ms (beats 84%)
// Memory   : 41276000 (beats 95%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int maximumSwap(int num) {
        char[] digits = Integer.toString(num).toCharArray();
        int[] lastIndex = new int[10];
        for (int i = 0; i < digits.length; i++) {
            lastIndex[digits[i] - '0'] = i;
        }
        for (int i = 0; i < digits.length; i++) {
            int current = digits[i] - '0';
            for (int d = 9; d > current; d--) {
                if (lastIndex[d] > i) {
                    char temp = digits[i];
                    digits[i] = digits[lastIndex[d]];
                    digits[lastIndex[d]] = temp;
                    return Integer.parseInt(new String(digits));
                }
            }
        }
        return num;
    }
}