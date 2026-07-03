package com.example.springsql.dto;

import java.time.LocalDateTime;

public class VehicleResponse {

    private Long id;
    private String plateNumber;
    private String brand;
    private String model;
    private Integer manufacturingYear;
    private LocalDateTime createdAt;

    public VehicleResponse(Long id, String plateNumber, String brand, String model,
            Integer manufacturingYear, LocalDateTime createdAt) {
        this.id = id;
        this.plateNumber = plateNumber;
        this.brand = brand;
        this.model = model;
        this.manufacturingYear = manufacturingYear;
        this.createdAt = createdAt;
    }


    public Long getId() {
        return id;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public Integer getManufacturingYear() {
        return manufacturingYear;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
