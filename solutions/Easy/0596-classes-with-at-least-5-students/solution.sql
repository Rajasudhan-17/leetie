-- ──────────────────────────────────────────────────
-- Problem  : 596. Classes With at Least 5 Students
-- Difficulty: Easy
-- Tags     : Database
-- Link     : https://leetcode.com/problems/classes-with-at-least-5-students/
-- Runtime  : 993 ms (beats 5%)
-- Memory   : 0B (beats 100%)
-- Language : mysql
-- Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
-- Synced by: leetie
-- ──────────────────────────────────────────────────

# Write your MySQL query statement below
select class from Courses group by class having count(*)>=5;