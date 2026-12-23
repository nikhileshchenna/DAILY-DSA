CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN

  RETURN (
         with subtable as (select id,salary,dense_rank() over(order by salary desc) as ranking from Employee )  select distinct salary from subtable where ranking = N

        

  );
END