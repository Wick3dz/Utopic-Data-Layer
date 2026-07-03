--SOAL NO.6
SET search_path TO fifapp_credit;
CREATE OR REPLACE PROCEDURE generate_installments(
	p_application_id BIGINT
)
LANGUAGE plpgsql
AS $$
DECLARE
	v_application_date DATE;
	v_loan_amount NUMERIC;
	v_tenor_months INT;
	v_status VARCHAR;
	v_installment_amount NUMERIC;
	i INT;
	
BEGIN
	SELECT application_date, loan_amount, tenor_months, status
	INTO v_application_date, v_loan_amount, v_tenor_months, v_status
	FROM fifapp_credit.credit_applications
	WHERE id = p_application_id;
	
	--error handling
	IF NOT FOUND THEN
    RAISE EXCEPTION 'Application % not found', p_application_id
            USING ERRCODE = 'P0002';
    END IF;

	IF v_status IS DISTINCT FROM 'APPROVED' THEN
	RAISE NOTICE 'Application % is not approved, will be skipped.', p_application_id;
	return;
	END IF;
	
	IF EXISTS (
	    SELECT 1 
	    FROM fifapp_credit.installments 
	    WHERE credit_application_id = p_application_id
	) THEN
	    RAISE NOTICE 'Installments already exist for application %, will be skipped.', p_application_id;
	    RETURN;
	END IF;
	
	RAISE NOTICE '--- START generate_installments for App ID: % ---', p_application_id;

	    v_installment_amount := calculate_monthly_installment(v_loan_amount, v_tenor_months);
		RAISE NOTICE 'Monthly Installment Amount: %', v_installment_amount;

	lock table fifapp_credit.installments in exclusive mode;
	
    FOR i IN 1..v_tenor_months LOOP
	RAISE NOTICE 'Creating installment #% → Due Date: %',
	            i, (v_application_date + (i || ' month')::interval);

        INSERT INTO fifapp_credit.installments (
            credit_application_id,
            installment_number,
            due_date,
            amount,
            paid_amount,
            outstanding_amount,
            payment_date,
            days_overdue,
            status,
            created_at,
            updated_at
        )
        VALUES (
            p_application_id,
            i,
            v_application_date + (i || ' month')::interval,
            v_installment_amount,
            0,
            v_installment_amount,
            NULL,
            0,
            'UNPAID',
            NOW(),
            NOW()
        );
    END LOOP;


    RAISE NOTICE 'SUCCESS: % installments created for Application %',
        v_tenor_months, p_application_id;

    RAISE NOTICE '--- END generate_installments ---';

END;
$$;

SELECT *
FROM fifapp_credit.credit_applications
WHERE id = 3;

SELECT *
FROM fifapp_credit.installments;

CALL generate_installments(3);

SELECT *
FROM fifapp_credit.installments
WHERE credit_application_id = 3
ORDER BY installment_number;

DELETE FROM fifapp_credit.installments WHERE credit_application_id = 3;
