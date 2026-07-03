package com.example.springsql.controller;

import org.springframework.web.bind.annotation.*;

import com.example.springsql.dto.CreateVehicleRequest;
import com.example.springsql.dto.VehicleResponse;
import com.example.springsql.service.VehicleService;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping("/{id}")
    public VehicleResponse getById(@PathVariable Long id) {
        return vehicleService.getVehicleById(id);
    }

    @PostMapping
    public VehicleResponse create(@RequestBody CreateVehicleRequest request) {
        return vehicleService.createVehicle(request);
    }
}
