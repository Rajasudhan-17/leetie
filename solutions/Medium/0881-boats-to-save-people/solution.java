// ──────────────────────────────────────────────────
// Problem  : 881. Boats to Save People
// Difficulty: Medium
// Tags     : Array, Two Pointers, Greedy, Sorting, Timsort
// Link     : https://leetcode.com/problems/boats-to-save-people/
// Runtime  : 20 ms (beats 92%)
// Memory   : 55720000 (beats 89%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int left=0;
        int right=people.length-1;
        int boats=0;
        while(left<=right){
            if(people[left]+people[right]<=limit){
                left++;
            }
            right--;
            boats++;
        }
        return boats;
    }
}