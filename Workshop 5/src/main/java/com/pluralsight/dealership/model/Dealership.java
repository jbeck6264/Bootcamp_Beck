
package com.pluralsight.dealership.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.util.List;
import java.util.ArrayList;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "dealerships")
public class Dealership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dealership_id")
    private int dealershipId;

    private String name;

    private String address;

    private String phone;

    @OneToMany
    @JoinColumn(name = "dealership_id")
    private List<Vehicle> vehicles = new ArrayList<>();

    public Dealership() {
    }
}