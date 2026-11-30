// ──────────────────────────────────────────────────
// Problem  : 384. Shuffle an Array
// Difficulty: Medium
// Tags     : Array, Math, Design, Randomized
// Link     : https://leetcode.com/problems/shuffle-an-array/
// Runtime  : 50 ms (beats 85%)
// Memory   : 52092000 (beats 41%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    private final int[] original;
    private int[] current;
    private final Random rand;

    public Solution(int[] nums) {
        this.original = nums.clone();
        this.current = nums.clone();
        this.rand = new Random();
    }
    
    public int[] reset() {
        current = original.clone();
        return current;
    }
    
    public int[] shuffle() {
        for (int i = current.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int temp = current[i];
            current[i] = current[j];
            current[j] = temp;
        }
        return current;
    }
}