package com.pluralsight.dealership.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    private int vin;

    private int year;
    private String make;
    private String model;

    @Column(name = "vehicle_type")
    private String vehicleType;
    private String color;
    private int odometer;
    private BigDecimal price;
    private boolean sold;

}