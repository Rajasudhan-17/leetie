// ──────────────────────────────────────────────────
// Problem  : 991. Broken Calculator
// Difficulty: Medium
// Tags     : Math, Greedy
// Link     : https://leetcode.com/problems/broken-calculator/
// Runtime  : 0 ms (beats 100%)
// Memory   : 41568000 (beats 69%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int brokenCalc(int startValue, int target) {
        int res=0;
        while(target>startValue){
            if(target%2!=0){
                target+=1;
                res++;
            }
            else{
                target/=2;
                res++;
            }
        }
        return res+(startValue-target);
    }
}