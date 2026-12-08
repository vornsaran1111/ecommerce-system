select * from orders where id = '1a6ee236-d730-4796-89e8-35076c07b76f';

select * from credit_entries  where customer_id = '01a0d809-685e-70bf-a8dd-cacec1c5146a';
select * from credit_histories  where customer_id = '01a0d809-685e-70bf-a8dd-cacec1c5146a';


select * from payments where order_id = 'c9d27082-0dd2-42cd-bba5-d873b4efa270';
select * from credit_entries;
select * from credit_histories;

insert into credit_entries (id, customer_id, total_credit_amount)
values (uuidv4(), '01a0d809-685e-70bf-a8dd-cacec1c5146a',50000);

insert into credit_histories (id, amount, customer_id, transaction_type)
values (uuidv4(), 50000, '01a0d809-685e-70bf-a8dd-cacec1c5146a', 'CREDIT');
