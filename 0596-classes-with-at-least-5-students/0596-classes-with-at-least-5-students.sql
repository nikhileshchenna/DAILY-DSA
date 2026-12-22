# Write your MySQL query statement below
with countofstds as (select class,count(*) as cnt from Courses group by class ) select class from countofstds where cnt >= 5;