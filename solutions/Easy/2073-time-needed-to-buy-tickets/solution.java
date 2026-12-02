// ──────────────────────────────────────────────────
// Problem  : 2073. Time Needed to Buy Tickets
// Difficulty: Easy
// Tags     : Array, Queue, Simulation
// Link     : https://leetcode.com/problems/time-needed-to-buy-tickets/
// Runtime  : 12 ms (beats 16%)
// Memory   : 45820000 (beats 18%)
// Language : java
// Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q = new LinkedList<>();
        for (int t : tickets) {
            q.offer(t);
        }

        int time = 0;
        while (!q.isEmpty()) {
            int curr = q.poll() - 1;
            time++;

            if (curr > 0) {
                q.offer(curr);
            }

            if (k == 0) {
                if (curr == 0) return time;
                k = q.size() - 1;
            } else {
                k--;
            }
        }

        return time;
    }
}