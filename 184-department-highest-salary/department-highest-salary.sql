select d.name as Department,
       e.name as Employee,
       salary as Salary
from Employee e
join Department d on e.departmentId=d.id 
where salary in(
select max(e2.salary) from Employee e2
where e2.departmentId=e.departmentId)