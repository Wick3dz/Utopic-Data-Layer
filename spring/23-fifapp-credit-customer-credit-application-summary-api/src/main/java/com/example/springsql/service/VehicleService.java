package com.example.springsql.service;

import com.example.springsql.entity.Vehicle;
import com.example.springsql.dto.*;

public interface VehicleService {
    
    VehicleResponse getVehicleById(Long id);

    VehicleResponse createVehicle(CreateVehicleRequest request);

}
