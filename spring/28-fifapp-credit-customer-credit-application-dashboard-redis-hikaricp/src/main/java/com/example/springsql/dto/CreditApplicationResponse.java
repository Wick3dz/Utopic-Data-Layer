package com.example.springsql.dto;

import java.math.BigDecimal;

public class CreditApplicationResponse {

    private Long id;

    private Long customerId;

    private String customerName;

    private Long vehicleId;

    private String plateNumber;
    
    private Long branchId;

    private BigDecimal loanAmount;

    private Integer tenorMonth;

    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public CreditApplicationResponse(Long id, Long customerId, String customerName, Long vehicleId, String plateNumber,
            Long branchId, BigDecimal loanAmount, Integer tenorMonth, String status) {
        this.id = id;
        this.customerId = customerId;
        this.customerName = customerName;
        this.vehicleId = vehicleId;
        this.plateNumber = plateNumber;
        this.branchId = branchId;
        this.loanAmount = loanAmount;
        this.tenorMonth = tenorMonth;
        this.status = status;
    }

    public CreditApplicationResponse(){
        
    }
}
