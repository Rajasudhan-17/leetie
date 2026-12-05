// ──────────────────────────────────────────────────
// Problem  : 844. Backspace String Compare
// Difficulty: Easy
// Tags     : Two Pointers, String, Stack, Simulation
// Link     : https://leetcode.com/problems/backspace-string-compare/
// Runtime  : 0 ms (beats 100%)
// Memory   : 42116000 (beats 94%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean backspaceCompare(String s, String t) {
        int i=s.length()-1;
        int j=t.length()-1;
        while(i>=0 || j>=0){
            i=next(s,i);
            j=next(t,j);
            if(i>=0 && j>=0){
                if(s.charAt(i)!=t.charAt(j)){
                    return false;
                }
            }
            else if(i>=0 || j>=0){
                return false;
            }
            i--;
            j--;
        }
        return true;
    }
    public int next(String s,int idx){
        int skip=0;
        while(idx>=0){
            if(s.charAt(idx)=='#'){
                idx--;
                skip++;
            }
            else if(skip>0){
                idx--;
                skip--;
            }
            else{
                break;
            }
        }
        return idx;
    }
}