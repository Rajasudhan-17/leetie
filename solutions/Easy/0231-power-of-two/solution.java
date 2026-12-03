// ──────────────────────────────────────────────────
// Problem  : 231. Power of Two
// Difficulty: Easy
// Tags     : Math, Bit Manipulation, Recursion
// Link     : https://leetcode.com/problems/power-of-two/
// Runtime  : 2 ms (beats 49%)
// Memory   : 42144000 (beats 52%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n==1) return true;
        if(n%2!=0 || n<=0) return false;
        return isPowerOfTwo(n/2);
    }
}