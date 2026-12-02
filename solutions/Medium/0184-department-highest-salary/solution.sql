-- ──────────────────────────────────────────────────
-- Problem  : 184. Department Highest Salary
-- Difficulty: Medium
-- Tags     : Database
-- Link     : https://leetcode.com/problems/department-highest-salary/
-- Runtime  : 103 ms (beats 0%)
-- Memory   : 0B (beats 0%)
-- Language : mysql
-- Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
-- Synced by: leetie
-- ──────────────────────────────────────────────────

# Write your MySQL query statement below
select d.name as Department,e.name as Employee,e.salary as Salary from Employee e join Department d on e.departmentId=d.id group by e.departmentId having MAX(e.salary);