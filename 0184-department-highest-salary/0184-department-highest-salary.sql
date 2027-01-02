# Write your MySQL query statement below
-- with subtable as (select departmentId as id,max(salary) as maxsal from Employee group by departmentId)
-- select t2.name as Department,t1.name as Employee,t1.salary as Salary from Employee t1 join Department t2 on

with combine as (select t1.name as Employee,t1.salary as salary,t2.name as Department, t1.departmentId as id from Employee t1  join Department t2 on t1.departmentId = t2.id)

select Department,Employee,salary from combine c where salary = (select max(salary) from combine where id= c.id)