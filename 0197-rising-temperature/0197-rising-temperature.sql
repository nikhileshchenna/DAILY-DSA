# Write your MySQL query statement below
select sec.id as id from Weather fst join Weather sec on sec.recorddate = date_add(fst.recorddate,interval 1 day) where sec.temperature>fst.temperature; 