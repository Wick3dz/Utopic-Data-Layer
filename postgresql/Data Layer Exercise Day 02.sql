SET search_path TO fifapp_credit;


--1. Buat index agar pencarian customer berdasarkan city lebih cepat.
SELECT *
FROM customers
WHERE city = 'Bogor';
--jawaban
create index idx_customers_city on customers (city);
EXPLAIN ANALYZE SELECT city FROM customers WHERE city = 'Bogor';

--2. Buat index agar filter berdasarkan income_range lebih cepat.
SELECT *
FROM customers
WHERE income_range = 'HIGH';
--jawaban
create index idx_customers_incomerange on customers (income_range);
EXPLAIN ANALYZE SELECT income_range FROM customers WHERE income_range = 'HIGH';

--3. Buat composite index untuk mempercepat query tersebut.
SELECT *
FROM dealers
WHERE city = 'Jakarta'
  AND region = 'Jabodetabek';
--jawaban
CREATE INDEX idx_installment_city_region ON dealers (city,region);
EXPLAIN ANALYZE SELECT * FROM dealers WHERE city = 'Jakarta' AND region = 'Jabodetabek';

--4. SKIP karena primary key adalah index
SELECT *
FROM vehicles
WHERE dealer_id = 10;

--5. Buat composite index untuk mempercepat pencarian berdasarkan brand dan model.
SELECT *
FROM vehicles
WHERE brand = 'Honda'
  AND model = 'Motor Model 2';
--jawaban
create index idx_vehicles_brand_model on vehicles (brand, model);
EXPLAIN ANALYZE SELECT * FROM vehicles WHERE brand = 'Honda' AND model = 'Motor Model 2';

--6. Buat composite index untuk mempercepat filter berdasarkan vehicle_type dan vehicle_category.
SELECT *
FROM vehicles
WHERE vehicle_type = 'Car'
  AND vehicle_category = 'MPV';
--jawaban
CREATE INDEX idx_vehicles_type_category ON vehicles (vehicle_type, vehicle_category);
EXPLAIN ANALYZE SELECT * FROM vehicles WHERE vehicle_type = 'Car' AND vehicle_category = 'MPV';

--7. Buat index untuk mempercepat pencarian berdasarkan customer_id.
SELECT *
FROM credit_applications
WHERE customer_id = 1001;
--jawaban
create index idx_credit_applications_customer_id on credit_applications (customer_id);
EXPLAIN ANALYZE SELECT customer_id FROM credit_applications WHERE customer_id = 1001;

--8. Buat index untuk mempercepat pencarian berdasarkan vehicle_id.
SELECT *
FROM credit_applications
WHERE vehicle_id = 501;
--jawaban
create index idx_credit_applications_vehicle_id on credit_applications (vehicle_id);
EXPLAIN ANALYZE SELECT vehicle_id FROM credit_applications WHERE vehicle_id = 501;

--9. Buat index untuk mempercepat pencarian berdasarkan branch_id.
SELECT *
FROM credit_applications
WHERE branch_id = 3;
--jawaban
create index idx_credit_applications_branch_id on credit_applications (branch_id);
EXPLAIN ANALYZE SELECT branch_id FROM credit_applications WHERE branch_id = 3;

--10. Buat index untuk mempercepat pencarian berdasarkan created_by.
SELECT *
FROM credit_applications
WHERE created_by = 15;
--jawaban
create index idx_credit_applications_created_by on credit_applications (created_by);
EXPLAIN ANALYZE SELECT created_by FROM credit_applications WHERE created_by = 15;

--11. Buat index untuk mempercepat pencarian berdasarkan application_date.
SELECT *
FROM credit_applications
WHERE application_date = DATE '2026-06-01';
--jawaban
create index idx_credit_applications_application_date on credit_applications (application_date);
EXPLAIN ANALYZE SELECT application_date FROM credit_applications WHERE application_date = DATE '2026-06-01';

--12. Buat index untuk mempercepat filter berdasarkan status.
SELECT *
FROM credit_applications
WHERE status = 'MANUAL_REVIEW';
--jawaban
create index idx_credit_applications_status on credit_applications (status);
EXPLAIN ANALYZE SELECT status FROM credit_applications WHERE status = 'MANUAL_REVIEW';

--13. Buat composite index untuk mempercepat query dashboard tersebut.
SELECT *
FROM credit_applications
WHERE branch_id = 3
  AND application_date BETWEEN DATE '2026-06-01' AND DATE '2026-06-30'
  AND status = 'APPROVED';
--jawaban
CREATE INDEX idx_credit_applications_branchid_date_status
ON credit_applications (branch_id, application_date, status);
EXPLAIN ANALYZE SELECT * FROM credit_applications WHERE branch_id = 3 AND 
application_date BETWEEN DATE '2026-06-01' AND DATE '2026-06-30' 
AND status = 'APPROVED';

--14. Buat index untuk mempercepat pencarian berdasarkan assessed_by.
SELECT *
FROM risk_assessments
WHERE assessed_by = 705;
--jawaban
create index idx_risk_assessments_assessed_by on risk_assessments (assessed_by);
EXPLAIN ANALYZE SELECT assessed_by FROM risk_assessments WHERE assessed_by = 705;

--15. Buat index untuk mempercepat filter berdasarkan decision.
SELECT *
FROM risk_assessments
WHERE decision = 'APPROVED';
--jawaban
create index idx_risk_assessments_decision on risk_assessments (decision);
EXPLAIN ANALYZE SELECT decision FROM risk_assessments WHERE decision = 'APPROVED';

--16. Buat index untuk mempercepat filter berdasarkan risk_level.
SELECT *
FROM risk_assessments
WHERE risk_level = 'HIGH';
--jawaban
create index idx_risk_assessments_risk_level on risk_assessments (risk_level);
EXPLAIN ANALYZE SELECT risk_level FROM risk_assessments WHERE risk_level = 'HIGH';

--17. Buat index untuk mempercepat pencarian berdasarkan assessed_at.
SELECT *
FROM risk_assessments
WHERE assessed_at >= TIMESTAMP '2026-06-01 00:00:00';
--jawaban
create index idx_risk_assessments_assessed_at on risk_assessments (assessed_at);
EXPLAIN ANALYZE SELECT assessed_at FROM risk_assessments
WHERE assessed_at >= TIMESTAMP '2026-06-01 00:00:00';

--18. Buat index untuk mempercepat pencarian berdasarkan credit_application_id.
SELECT *
FROM installments
WHERE credit_application_id = 29972;
--jawaban
create index idx_installments_credit_application_id on installments (credit_application_id);
EXPLAIN ANALYZE SELECT credit_application_id FROM installments
WHERE credit_application_id = 29972;

--19. Buat index untuk mempercepat pencarian berdasarkan due_date.
SELECT *
FROM installments
WHERE due_date = DATE '2026-06-25';
--jawaban
create index idx_installments_due_date on installments (due_date);
EXPLAIN ANALYZE SELECT due_date FROM installments
WHERE due_date = DATE '2026-06-25';

--20. Buat index untuk mempercepat filter berdasarkan status.
SELECT *
FROM installments
WHERE status = 'UNPAID';
--jawaban
create index idx_installments_status on installments (status);
EXPLAIN ANALYZE SELECT status FROM installments
WHERE status =  'UNPAID';

--21. Buat composite index untuk mempercepat query berdasarkan status dan due_date.
SELECT *
FROM installments
WHERE status = 'UNPAID'
  AND due_date <= DATE '2026-06-25';
--jawaban
CREATE INDEX idx_installments_status_duedate ON installments (status, due_date);
EXPLAIN ANALYZE SELECT * FROM installments WHERE status = 'UNPAID' AND due_date  <= DATE '2026-06-25';

--22. Buat index untuk mempercepat pencarian berdasarkan installment_id.
SELECT *
FROM payments
WHERE installment_id = 2001;
--jawaban
create index idx_payments_installment_id on payments (installment_id);
EXPLAIN ANALYZE SELECT installment_id FROM payments
WHERE installment_id =  2001;

--23. Buat index untuk mempercepat pencarian berdasarkan paid_by.
SELECT *
FROM payments
WHERE paid_by = 12;
--jawaban
create index idx_payments_paid_by on payments (paid_by);
EXPLAIN ANALYZE SELECT paid_by FROM payments
WHERE paid_by =  12;

--24. Buat index untuk mempercepat pencarian berdasarkan payment_date.
SELECT *
FROM payments
WHERE payment_date = DATE '2026-06-25';
--jawaban
create index idx_payments_payment_date on payments (payment_date);
EXPLAIN ANALYZE SELECT payment_date FROM payments
WHERE payment_date =  DATE '2026-06-25';

--25. Buat composite index untuk mempercepat query berdasarkan payment_method dan payment_channel.
SELECT *
FROM payments
WHERE payment_method = 'TRANSFER'
  AND payment_channel = 'MOBILE_APP';
--jawaban
CREATE INDEX payments_payment_method_payment_channel ON payments (payment_method, payment_channel);
EXPLAIN ANALYZE SELECT * FROM payments WHERE payment_method = 'TRANSFER' AND payment_channel  = 'MOBILE_APP';

--26. Buat index untuk mempercepat pencarian berdasarkan user_id.
SELECT *
FROM audit_logs
WHERE user_id = 5;
--jawaban
create index audit_logs_user_id on audit_logs (user_id);
EXPLAIN ANALYZE SELECT user_id FROM audit_logs
WHERE user_id = 5;

--27. Buat composite index untuk mempercepat pencarian berdasarkan entity_name dan entity_id.
SELECT *
FROM audit_logs
WHERE entity_name = 'credit_applications'
  AND entity_id = 1001;
--jawaban
create index idx_audit_logs_entity_name_entity_id on audit_logs (entity_name, entity_id);
EXPLAIN ANALYZE SELECT * FROM audit_logs
WHERE entity_name = 'credit_applications' AND entity_id = 1001;

--28. Buat index untuk mempercepat filter berdasarkan action.
SELECT *
FROM audit_logs
WHERE action = 'UPDATE';
--jawaban
create index audit_logs_action on audit_logs (action);
EXPLAIN ANALYZE SELECT action FROM audit_logs
WHERE action = 'UPDATE';

--29. Buat index untuk mempercepat pencarian berdasarkan created_at.
SELECT *
FROM audit_logs
WHERE created_at >= TIMESTAMP '2026-06-01 00:00:00';
--jawaban
create index audit_logs_created_at on audit_logs (created_at);
EXPLAIN ANALYZE SELECT created_at FROM audit_logs
WHERE created_at >= TIMESTAMP '2026-06-01 00:00:00';
