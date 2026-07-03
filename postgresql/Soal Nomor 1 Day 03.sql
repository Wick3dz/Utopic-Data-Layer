--SOAL NO. 1
SET search_path TO fifapp_credit;
CREATE OR REPLACE FUNCTION calculate_loan_amount(
	p_vehicle_price NUMERIC,
	p_dp_amount numeric
)
RETURNs numeric
LANGUAGE plpgsql
AS $$
BEGIN
	return round((p_vehicle_price - p_dp_amount), 2);
END $$;

SELECT calculate_loan_amount(100000000, 2000000);


