// ──────────────────────────────────────────────────
// Problem  : 3074. Apple Redistribution into Boxes
// Difficulty: Easy
// Tags     : Array, Greedy, Sorting
// Link     : https://leetcode.com/problems/apple-redistribution-into-boxes/
// Runtime  : 4 ms (beats 92%)
// Memory   : 43820000 (beats 74%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int sum=0;
        for(int i:apple){
            sum+=i;
        }
        Arrays.sort(capacity);
        int pt=capacity.length-1;
        int res=0;
        while(sum!=0){
            if(capacity[pt]<sum){
                sum-=capacity[pt];
                res++;
                pt--;
            }
            // else if(capacity[pt]>sum){
            else{
                sum=0;
                res++;
            }
        }
        return res;
    }
}