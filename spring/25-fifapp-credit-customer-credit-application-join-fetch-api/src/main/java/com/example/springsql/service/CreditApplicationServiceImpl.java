package com.example.springsql.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.springsql.dao.*;
import com.example.springsql.dto.*;
import com.example.springsql.entity.*;
import com.example.springsql.common.*;

import jakarta.transaction.Transactional;
@Service
public class CreditApplicationServiceImpl implements CreditApplicationService {

    private static final String SUBMITTED_STATUS = "SUBMITTED";

    private final CreditApplicationRepository creditApplicationRepository;

    private final CustomerRepository customerRepository;

    private final VehicleRepository vehicleRepository;

    public CreditApplicationServiceImpl(CreditApplicationRepository creditApplicationRepository,
            CustomerRepository customerRepository,
            VehicleRepository vehicleRepository) {
        this.creditApplicationRepository = creditApplicationRepository;
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public List<CreditApplicationResponse> getAllCreditApplications(String status) {

            List<CreditApplication> applications;

            if (status != null && !status.isBlank()) {
                    applications = creditApplicationRepository.findByStatusWithCustomerAndVehicle(status);
            } else {
                    applications = creditApplicationRepository.findAllWithCustomerAndVehicle();
            }

            return applications.stream()
                            .map(this::toResponse)
                            .toList();
    }

    @Override
    public CreditApplicationResponse createCreditApplication(CreateCreditApplicationRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException(request.getCustomerId()));
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new VehicleNotFoundException(request.getVehicleId()));

        CreditApplication creditApplication = new CreditApplication(
                customer,
                vehicle,
                request.getLoanAmount(),
                request.getTenorMonth(),
                SUBMITTED_STATUS);

        CreditApplication savedCreditApplication = creditApplicationRepository.save(creditApplication);

        return toResponse(savedCreditApplication);
    }

    @Override
    public CreditApplicationResponse getCreditApplicationById(Long id) {
        return creditApplicationRepository.findById(id)
                .map(this::toResponse)
                .orElse(null);
    }

    private CreditApplicationResponse toResponse(CreditApplication creditApplication) {
        Customer customer = creditApplication.getCustomer();
        Vehicle vehicle = creditApplication.getVehicle();

        return new CreditApplicationResponse(
                creditApplication.getId(),
                customer.getId(),
                customer.getFullName(),
                vehicle.getId(),
                vehicle.getPlateNumber(),
                creditApplication.getLoanAmount(),
                creditApplication.getTenorMonth(),
                creditApplication.getStatus());
    }


    @Override
    public CreditApplicationSummaryResponse getCreditApplicationSummary(Long id) {
        return creditApplicationRepository.findById(id)
                        .map(this::toSummaryResponse)
                        .orElse(null);
    }

    private CreditApplicationSummaryResponse toSummaryResponse(CreditApplication creditApplication) {
        Customer customer = creditApplication.getCustomer();
        Vehicle vehicle = creditApplication.getVehicle();
        String vehicleName = vehicle.getBrand() + " " + vehicle.getModel();

        return new CreditApplicationSummaryResponse(
                creditApplication.getId(),
                creditApplication.getStatus(),
                customer.getFullName(),
                customer.getPhoneNumber(),
                vehicleName,
                vehicle.getPlateNumber(),
                creditApplication.getLoanAmount(),
                creditApplication.getTenorMonth());
}

    


}
