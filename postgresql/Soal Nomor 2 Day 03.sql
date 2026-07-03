--SOAL NO. 2
SET search_path TO fifapp_credit;
CREATE OR REPLACE FUNCTION calculate_monthly_installment(
	p_loan_amount NUMERIC,
	p_tenor_month INT
)
RETURNs numeric
LANGUAGE plpgsql
AS $$
BEGIN
	return round((p_loan_amount / p_tenor_month), 2);
END $$;

SELECT calculate_monthly_installment(100000000, 4);


