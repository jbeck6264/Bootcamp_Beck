CREATE DATABASE IF NOT EXISTS dealership;

USE dealership;

CREATE TABLE IF NOT EXISTS dealerships (
                                           dealership_id INT AUTO_INCREMENT PRIMARY KEY,
                                           name VARCHAR(50) NOT NULL,
    address VARCHAR(50),
    phone VARCHAR(12)
    );

CREATE TABLE IF NOT EXISTS vehicles (
                                        VIN INT PRIMARY KEY,
                                        year INT,
                                        make VARCHAR(50),
    model VARCHAR(50),
    vehicle_type VARCHAR(50),
    color VARCHAR(30),
    odometer INT,
    price DECIMAL(12,2),
    sold BOOLEAN
    );

CREATE TABLE IF NOT EXISTS inventory (
                                         dealership_id INT,
                                         VIN INT,
                                         PRIMARY KEY (dealership_id, VIN),
    FOREIGN KEY (dealership_id) REFERENCES dealerships(dealership_id),
    FOREIGN KEY (VIN) REFERENCES vehicles(VIN)
    );