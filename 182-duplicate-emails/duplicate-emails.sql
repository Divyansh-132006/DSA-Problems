# Write your MySQL query statement below
select email AS Email
from person
group by email
having Count(email)>1