package com.example.springsql.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.springsql.dao.VehicleRepository;
import com.example.springsql.dto.CreateVehicleRequest;
import com.example.springsql.dto.VehicleResponse;
import com.example.springsql.entity.Vehicle;

import jakarta.transaction.Transactional;

@Service
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleServiceImpl(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }


    @Override
    public VehicleResponse getVehicleById(Long id) {
        Optional<Vehicle> vehicle = vehicleRepository.findById(id);

        if (vehicle.isPresent()) {
            return toResponse(vehicle.get());
        }

        return null;
    }


    @Override
    @Transactional
    public VehicleResponse createVehicle(CreateVehicleRequest request) {

        Vehicle vehicle = new Vehicle();
        vehicle.setPlateNumber(request.getPlateNumber());
        vehicle.setBrand(request.getBrand());
        vehicle.setModel(request.getModel());
        vehicle.setManufacturingYear(request.getManufacturingYear());

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return toResponse(savedVehicle);
    }


    private VehicleResponse toResponse(Vehicle vehicle) {
        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getPlateNumber(),
                vehicle.getBrand(),
                vehicle.getModel(),
                vehicle.getManufacturingYear(),
                vehicle.getCreatedAt());
    }
}