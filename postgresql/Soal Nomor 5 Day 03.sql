--SOAL NO 5
SET search_path TO fifapp_credit;
CREATE OR REPLACE PROCEDURE update_credit_application_status(
    p_application_id BIGINT
)
LANGUAGE plpgsql
AS $$
DECLARE
    v_birth_date DATE;
    v_income NUMERIC;
    v_age INT;

    v_loan_amount NUMERIC;
    v_tenor_months INT;
    v_installment NUMERIC;
    v_dbr NUMERIC;
    v_status VARCHAR;
    v_reason TEXT;
BEGIN
    SELECT c.birth_date, c.monthly_income,
           ca.loan_amount, ca.tenor_months
    INTO v_birth_date, v_income, v_loan_amount, v_tenor_months
    FROM fifapp_credit.credit_applications ca
    JOIN fifapp_credit.customers c ON ca.customer_id = c.id
    WHERE ca.id = p_application_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Credit application not found: %', p_application_id
            USING ERRCODE = 'P0002';
    END IF;

    IF v_birth_date IS NULL THEN
        RAISE EXCEPTION 'Customer birth date cannot be null for application ID: %', p_application_id
            USING ERRCODE = '22004';
    END IF;

    v_age := DATE_PART('year', AGE(v_birth_date));

    v_installment := calculate_monthly_installment(v_loan_amount, v_tenor_months);
    v_dbr := calculate_dbr(v_installment, v_income);
    v_status := determine_credit_status(v_dbr, v_age, v_income);


	v_reason := CASE
	    WHEN v_age < 21 THEN 'Rejected due minimum age policy'
	    WHEN v_income < 3000000 THEN 'Rejected due minimum salary policy'
	    WHEN v_dbr > 50 THEN 'Rejected due to risk policy or affordability issue'
	    WHEN v_dbr > 35 THEN 'Needs analyst review due to borderline profile'
	    ELSE 'Eligible based on score and income capacity'
	END;


    UPDATE fifapp_credit.credit_applications
    SET status = v_status,
        approved_at = CASE WHEN v_status = 'APPROVED' THEN NOW() END,
        rejected_at = CASE WHEN v_status = 'REJECTED' THEN NOW() END,
        manual_review_at = CASE WHEN v_status = 'MANUAL_REVIEW' THEN NOW() END,
        decision_reason = v_reason,
        updated_at = NOW()
    WHERE id = p_application_id;

RAISE NOTICE
    'App ID: %, Age: %, Income: %, Installment: %, DBR: %, Status: %',
    p_application_id, v_age, v_income, v_installment, v_dbr, v_status;
END;
$$;

SET search_path TO fifapp_credit;
SELECT * FROM CUSTOMERS;

SELECT * FROM CUSTOMERS WHERE income_range = 'MEDIUM';
SELECT * FROM credit_applications WHERE customer_id = 1;
CALL update_credit_application_status(1);