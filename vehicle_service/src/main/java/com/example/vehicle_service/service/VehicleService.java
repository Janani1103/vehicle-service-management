package com.example.vehicle_service.service;

import com.example.vehicle_service.model.Vehicle;
import java.util.List;

public interface VehicleService {
    Vehicle saveVehicle(Vehicle vehicle);
    List<Vehicle> getAllVehicles();
    List<Vehicle> getVehiclesByYear(int year);
    String getVehicleTypeByServiceId(Long id);
    void deleteVehiclesByYear(int year);
}
