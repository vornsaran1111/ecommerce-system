

insert into credit_entries (id, customer_id, total_credit_amount)
values (uuidv4(), '01a0d809-685e-70bf-a8dd-cacec1c5146a',50000);

insert into credit_histories (id, amount, customer_id, transaction_type)
values (uuidv4(), 50000, '01a0d809-685e-70bf-a8dd-cacec1c5146a', 'CREDIT');
