package com.example.springsql.dto;

import java.math.BigDecimal;

public class CreateCreditApplicationRequest {

    private Long customerId;

    private Long vehicleId;

    private Long branchId;

    private BigDecimal loanAmount;

    private Integer tenorMonth;

    public CreateCreditApplicationRequest(Long customerId, Long vehicleId, Long branchId, BigDecimal loanAmount,
            Integer tenorMonth) {
        this.customerId = customerId;
        this.vehicleId = vehicleId;
        this.branchId = branchId;
        this.loanAmount = loanAmount;
        this.tenorMonth = tenorMonth;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(BigDecimal loanAmount) {
        this.loanAmount = loanAmount;
    }

    public Integer getTenorMonth() {
        return tenorMonth;
    }

    public void setTenorMonth(Integer tenorMonth) {
        this.tenorMonth = tenorMonth;
    }
}
