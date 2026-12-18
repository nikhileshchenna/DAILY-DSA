# Write your MySQL query statement be
with temp_table AS (select email,count(*) as count from Person group by email) select email from temp_table where count>1;
