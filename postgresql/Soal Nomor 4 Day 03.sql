--SOAL NO. 4
SET search_path TO fifapp_credit;
CREATE OR REPLACE FUNCTION determine_credit_status(
    p_dbr_percentage NUMERIC,
    p_customer_age INTEGER,
    p_monthly_salary NUMERIC
)
RETURNS VARCHAR
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN CASE
        WHEN p_customer_age < 21 THEN 'REJECTED'

        WHEN p_monthly_salary < 3000000 THEN 'REJECTED'

        WHEN p_dbr_percentage <= 35 THEN 'APPROVED'

        WHEN p_dbr_percentage > 35 AND p_dbr_percentage <= 50 THEN 'MANUAL_REVIEW'

        WHEN p_dbr_percentage > 50 THEN 'REJECTED'

        ELSE 'REJECTED'
    END;
END;
$$;

SELECT determine_credit_status(8.89, 30, 8000000);

SELECT determine_credit_status(30, 22, 5000000);