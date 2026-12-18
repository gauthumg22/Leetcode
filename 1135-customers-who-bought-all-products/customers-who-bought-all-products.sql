# Write your MySQL query statement below
 select customer_id
        from Customer c
group by customer_id 
having count(Distinct product_key) =
    (select count(product_key) from Product)