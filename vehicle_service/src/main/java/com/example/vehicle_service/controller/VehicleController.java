package com.example.vehicle_service.controller;

import com.example.vehicle_service.model.Vehicle;
import com.example.vehicle_service.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    // POST: Add vehicle
    @PostMapping
    public ResponseEntity<Vehicle> addVehicle(@RequestBody Vehicle vehicle) {
        return new ResponseEntity<>(vehicleService.saveVehicle(vehicle), HttpStatus.CREATED);
    }

    // GET: All vehicles
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    // GET: Vehicles by service year
    @GetMapping("/year/{year}")
    public List<Vehicle> getVehiclesByYear(@PathVariable int year) {
        return vehicleService.getVehiclesByYear(year);
    }

    // GET: Vehicle type by service ID
    @GetMapping("/type/{id}")
    public String getVehicleTypeById(@PathVariable Long id) {
        return vehicleService.getVehicleTypeByServiceId(id);
    }

    // DELETE: Remove all records for a given year
    @DeleteMapping("/year/{year}")
    public ResponseEntity<String> deleteByYear(@PathVariable int year) {
        vehicleService.deleteVehiclesByYear(year);
        return new ResponseEntity<>("Records deleted for year: " + year, HttpStatus.OK);
    }
}

