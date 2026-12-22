# Write your MySQL query statement below
with filtered as (select id,movie,description,rating from Cinema where description != 'boring') select * from filtered where id % 2 = 1 order by rating desc;