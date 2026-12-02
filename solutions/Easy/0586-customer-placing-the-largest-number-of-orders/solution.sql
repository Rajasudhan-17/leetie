-- ──────────────────────────────────────────────────
-- Problem  : 586. Customer Placing the Largest Number of Orders
-- Difficulty: Easy
-- Tags     : Database
-- Link     : https://leetcode.com/problems/customer-placing-the-largest-number-of-orders/
-- Runtime  : 800 ms (beats 0%)
-- Memory   : 0B (beats 0%)
-- Language : mysql
-- Copyright: (c) 2026 Rajasudhan-17. All rights reserved.
-- Synced by: leetie
-- ──────────────────────────────────────────────────

# Write your MySQL query statement below
select MAX(customer_number) from Orders;