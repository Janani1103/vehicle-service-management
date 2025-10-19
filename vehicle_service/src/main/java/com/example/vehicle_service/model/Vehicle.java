package com.example.vehicle_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long serviceId;

    private String vehicleType;
    private String ownerName;
    private String registrationNo;
    private int serviceYear;
    private String serviceDetails;
}
