with mostorders as (select count(*) as countoforders,customer_number from Orders group by customer_number) select customer_number from mostorders where countoforders = (select max(countoforders) from mostorders);

