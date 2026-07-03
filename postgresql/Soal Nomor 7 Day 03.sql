--SOAL NO. 7
SET search_path TO fifapp_credit;
CREATE OR REPLACE PROCEDURE
finalize_credit_application(
	p_application_id BIGINT,
	p_processed_by_user_id BIGINT
)
LANGUAGE plpgsql
AS $$
DECLARE
	v_vehicle_price NUMERIC;
	v_dp_amount NUMERIC;
	v_tenor_months INT;
	v_birth_date DATE;
	v_income NUMERIC;

	v_age INT;
	v_loan_amount NUMERIC;
	v_installment NUMERIC;
	v_dbr NUMERIC;
	v_status VARCHAR;
	
	v_old_status VARCHAR;
	v_old_loan NUMERIC;
	
	v_income_score INT;
	v_age_score INT;
	v_loan_score INT;
	v_dbr_score INT;
	
	v_risk_score INT;
	v_risk_level VARCHAR;
	v_risk_id BIGINT;
	v_raw_risk_score INT;
	
BEGIN
RAISE NOTICE E'
==============================
FINALIZE CREDIT APPLICATION
==============================
Application ID : %
	', p_application_id;
    
	SELECT 
        ca.vehicle_price,
        ca.dp_amount,
        ca.tenor_months,
        ca.status,
        ca.loan_amount,
        c.birth_date,
        c.monthly_income
    INTO 
        v_vehicle_price,
        v_dp_amount,
        v_tenor_months,
        v_old_status,
        v_old_loan,
        v_birth_date,
        v_income
    FROM fifapp_credit.credit_applications ca
    JOIN fifapp_credit.customers c ON ca.customer_id = c.id
    WHERE ca.id = p_application_id
    FOR UPDATE;

	-- error handling
	IF v_birth_date IS NULL THEN
	    RAISE EXCEPTION 'Application ID % NOT FOUND', p_application_id;
	END IF;
	
	IF v_income IS NULL OR v_vehicle_price IS NULL OR v_dp_amount IS NULL THEN
	    RAISE EXCEPTION 'Invalid data: NULL value detected (income/vehicle/dp)';
	END IF;

	IF v_tenor_months <= 0 THEN
	    RAISE EXCEPTION 'Invalid tenor: must be > 0';
	END IF;
	
	IF v_income <= 0 THEN
	    RAISE EXCEPTION 'Invalid income: must be > 0';
	END IF;


	v_age := DATE_PART('year', AGE(v_birth_date));
	
	-- panggil function
    v_loan_amount := calculate_loan_amount(v_vehicle_price, v_dp_amount);
    v_installment := calculate_monthly_installment(v_loan_amount, v_tenor_months);
    v_dbr := calculate_dbr(v_installment, v_income);
    v_status := determine_credit_status(v_dbr, v_age, v_income);


RAISE NOTICE E'
--- CALCULATION RESULT ---
Loan Amount        : %
Monthly Installment: %
DBR               : %
Status Decision   : %

',
v_loan_amount, v_installment, v_dbr, v_status;

    --skoring
	v_income_score := CASE
	    WHEN v_income < 3000000 THEN 0
	    WHEN v_income < 5000000 THEN 60
	    ELSE 100
	END;
	
	v_age_score := CASE
	    WHEN v_age < 21 THEN 0
	    WHEN v_age < 25 THEN 60
	    ELSE 100
	END;
	
	v_loan_score := CASE
	    WHEN v_loan_amount <= (v_income * 12) THEN 100
	    WHEN v_loan_amount <= (v_income * 36) THEN 60
	    ELSE 30
	END;
	
	v_dbr_score := CASE
	    WHEN v_dbr <= 35 THEN 100
	    WHEN v_dbr <= 50 THEN 60
	    ELSE 0
	END;

	v_raw_risk_score := ROUND(
	    (v_income_score + v_age_score + v_loan_score + v_dbr_score) / 4.0
	)::INTEGER;

    
	--grading risk
    v_risk_score := v_raw_risk_score;

    IF v_risk_score >= 70 THEN
        v_risk_level := 'LOW';
    ELSIF v_risk_score >= 45 THEN
        v_risk_level := 'MEDIUM';
    ELSE
        v_risk_level := 'HIGH';
    END IF;
    
RAISE NOTICE E'
--- RISK ASSESSMENT ---
Income Score : %
Age Score    : %
Loan Score   : %
DBR Score    : %
-----------------------
Total Score  : %
Risk Level   : %

',
    v_income_score, v_age_score, v_loan_score, v_dbr_score,
    v_risk_score, v_risk_level;

	
	IF EXISTS (
	    SELECT 1 
	    FROM fifapp_credit.risk_assessments
	    WHERE credit_application_id = p_application_id
	) THEN
	    RAISE EXCEPTION 'Risk assessment already exists for Application ID %', p_application_id;
	END IF;
	

	--risk assessment
	INSERT INTO fifapp_credit.risk_assessments (
	    credit_application_id,
	    assessed_by,
	    risk_score,
	    risk_level,
	    decision,
	    income_score,
	    age_score,
	    loan_amount_score,
	    dbr_score,
	    previous_payment_score,
	    dbr_percentage,
	    notes,
	    assessed_at,
	    created_at,
	    updated_at
	)
	VALUES (
	    p_application_id,
	    p_processed_by_user_id,
	    v_risk_score,
	    v_risk_level,
	    v_status,
	    v_income_score,
	    v_age_score,
	    v_loan_score,
	    v_dbr_score,
	    NULL, 
	    v_dbr,
	    CONCAT('Done Assessment, DBR=', v_dbr),
	    NOW(),
	    NOW(),
	    NOW()
	)
	RETURNING id INTO v_risk_id;
    
    -- update application
	UPDATE fifapp_credit.credit_applications
	SET 
	    loan_amount = v_loan_amount,
	    approved_amount = CASE WHEN v_status = 'APPROVED' THEN v_loan_amount END,
	    status = v_status,
	    approved_at = CASE WHEN v_status = 'APPROVED' THEN NOW() END,
	    rejected_at = CASE WHEN v_status = 'REJECTED' THEN NOW() END,
	    manual_review_at = CASE WHEN v_status = 'MANUAL_REVIEW' THEN NOW() END,
	    updated_at = NOW()
	WHERE id = p_application_id;

	--error handling
	IF v_old_status NOT IN ('SUBMITTED', 'DRAFT') THEN
	    RAISE EXCEPTION 'Application % already processed with status %',
	        p_application_id, v_old_status;
	END IF;

	--generate installments
    IF v_status = 'APPROVED' THEN
	RAISE NOTICE E'
--- ACTION ---
Generating installments for Application ID: %
	',
	    p_application_id;

    CALL generate_installments(p_application_id);
	END IF;

    --audit logs
	 INSERT INTO fifapp_credit.audit_logs (
	    user_id,
	    entity_name,
	    entity_id,
	    action,
	    old_value,
	    new_value,
	    ip_address,
	    user_agent,
	    created_at
	)
	VALUES (
	    p_processed_by_user_id,
	    'CREDIT_APPLICATION',
	    p_application_id,
	
	    CASE 
	        WHEN v_status = 'APPROVED' THEN 'APPROVE'
	        WHEN v_status = 'REJECTED' THEN 'REJECT'
	        ELSE 'UPDATE'
	    END,
	
	    CONCAT('status=', v_old_status, ', loan=', v_old_loan),
	
	    CONCAT(
	        'status=', v_status,
	        ', loan=', v_loan_amount,
	        ', installment=', v_installment,
	        ', dbr=', v_dbr,
	        ', risk_id=', v_risk_id
	    ),
	
	    '10.10.4.28',       
	    'Mozilla/5.0 Training Browser',          
	    NOW()
	);
    
RAISE NOTICE E'
==============================
FINALIZE COMPLETED
Application ID : %
Final Status   : %
==============================

',
p_application_id, v_status;

	END $$;

-- 1. cek data
SELECT * FROM fifapp_credit.credit_applications WHERE id = 1;
SELECT * FROM fifapp_credit.credit_applications WHERE status = 'REJECTED';

SELECT id, status FROM fifapp_credit.credit_applications WHERE status = 'REJECTED';

-- 2. call procedure
CALL finalize_credit_application(1, 1);

-- 3. cek hasil
SELECT status FROM fifapp_credit.credit_applications WHERE id = 1;

-- 4. cek risk
SELECT * FROM fifapp_credit.risk_assessments WHERE credit_application_id = 1;

-- 5. cek installment
SELECT * FROM fifapp_credit.installments WHERE credit_application_id = 1;


--kalo mau coba ulang
DELETE FROM fifapp_credit.installments 
WHERE credit_application_id =245;

DELETE FROM fifapp_credit.risk_assessments 
WHERE credit_application_id =245;

DELETE FROM fifapp_credit.audit_logs  
WHERE entity_id = 245;


UPDATE fifapp_credit.credit_applications
SET status = 'SUBMITTED',
    approved_at = NULL,
    rejected_at = NULL,
    manual_review_at = NULL,
    decision_reason = NULL,
    updated_at = NOW()
WHERE id = 245;

CALL finalize_credit_application(245, 1);

CALL update_credit_application_status(245);

SELECT * FROM fifapp_credit.credit_applications WHERE id = 245;


