--SOAL NO. 3
SET search_path TO fifapp_credit;
CREATE OR REPLACE FUNCTION calculate_dbr(
	p_monthly_installment NUMERIC,
	p_monthly_income NUMERIC
)
RETURNs numeric
LANGUAGE plpgsql
AS $$
BEGIN
	return round(((p_monthly_installment / p_monthly_income) * 100), 2);
END $$;

SELECT calculate_dbr(2000000, 5000000);


