# Apex Luxury Sports Cars – Dealership REST API

## Project Overview

Apex Luxury Sports Cars is a car dealership application created to manage a collection of luxury and sports vehicles. The original application was developed using Java and object-oriented programming concepts.

For Workshop 5, the dealership application was expanded into a Spring Boot REST API. The API connects to a MySQL database and allows users to retrieve, add, update, search, and delete dealership vehicles.

The goal of this project was to practice Java development, database integration, REST API development, and testing HTTP requests.

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Maven
- Lombok
- IntelliJ IDEA
- MySQL Workbench
- Insomnia
- Git and GitHub

## Original Dealership Application

The original Apex Luxury Sports Cars application focused on managing luxury vehicles.

Features included:

- Display all available vehicles.
- Search vehicles by price range.
- Search by make and model.
- Search by year range.
- Search by color.
- Search by mileage.
- Search by vehicle type.
- Add new vehicles.
- Remove vehicles.
- Store vehicle information in a pipe-delimited CSV file.

The application helped demonstrate object-oriented programming, classes, methods, collections, enums, and file handling.

## Spring Boot REST API

The Workshop 5 project converted the dealership application into a REST API.

The application uses a layered structure:

- **Model:** Represents dealership and vehicle data.
- **Repository:** Communicates with the MySQL database using Spring Data JPA.
- **Service:** Handles application logic.
- **Controller:** Handles incoming HTTP requests and returns responses.

## API Features

### Vehicle Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/vehicles` | Retrieve all vehicles |
| GET | `/api/vehicles/{vin}` | Retrieve a vehicle by VIN |
| GET | `/api/vehicles/make?make=Ferrari` | Search by make |
| GET | `/api/vehicles/model?model=296 GTB` | Search by model |
| GET | `/api/vehicles/color?color=Red` | Search by color |
| GET | `/api/vehicles/type?type=Sports Car` | Search by vehicle type |
| GET | `/api/vehicles/price?minPrice=200000&maxPrice=400000` | Search by price range |
| GET | `/api/vehicles/year?minYear=2020&maxYear=2026` | Search by year range |
| GET | `/api/vehicles/mileage?minMiles=0&maxMiles=5000` | Search by mileage range |
| POST | `/api/vehicles` | Add a vehicle |
| PUT | `/api/vehicles/{vin}` | Update a vehicle |
| DELETE | `/api/vehicles/{vin}` | Delete a vehicle |

### Dealership Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/dealerships` | Retrieve all dealerships |
| GET | `/api/dealerships/{id}` | Retrieve a dealership by ID |
| POST | `/api/dealerships` | Add a dealership |
| PUT | `/api/dealerships/{id}` | Update a dealership |
| DELETE | `/api/dealerships/{id}` | Delete a dealership |

## Database

The project uses MySQL to store dealership and vehicle information.

Database name: `dealership`

Main tables:
- `dealerships`
- `vehicles`
- `inventory`

Spring Data JPA is used to connect the Java application to the MySQL database.

The SQL setup script is included in the project as `src/main/resources/dealership.sql`.

## Testing With Insomnia

Insomnia was used to test the REST API endpoints.

The following operations were tested:

- Retrieving all vehicles.
- Searching vehicles using different query parameters.
- Retrieving a vehicle using its VIN.
- Adding a vehicle using POST.
- Updating a vehicle using PUT.
- Deleting a vehicle using DELETE.
- Testing dealership operations.

Successful requests returned HTTP responses such as `200 OK`.

## Interesting Code Snippet

One interesting part of this project is the use of Spring Data JPA repository methods.

```java
public List<Vehicle> getVehiclesByMake(String make) {
    return vehicleRepository.findByMakeIgnoreCase(make);
}
```

This method allows the application to search for vehicles by make without needing to write a SQL query manually.

The `findByMakeIgnoreCase()` method automatically creates the database query through Spring Data JPA. This makes the code easier to read and reduces the amount of SQL that needs to be written.

## What I Learned

Throughout this project, I gained experience with:

- Building REST APIs using Spring Boot.
- Connecting Java applications to MySQL.
- Using Spring Data JPA repositories.
- Organizing projects using controllers, services, repositories, and models.
- Working with HTTP methods such as GET, POST, PUT, and DELETE.
- Testing API endpoints using Insomnia.
- Debugging database and application errors.
- Expanding an existing Java application into a REST API.

## Project Screenshots

Add screenshots of your actual Insomnia results and application here.

Suggested screenshots:
1. All vehicles returned through Insomnia.
2. Adding a vehicle successfully through Insomnia.
3. Searching vehicles by make or price.
4. Updating a vehicle successfully.
5. MySQL database tables.

## Conclusion

Apex Luxury Sports Cars started as a Java dealership application and was expanded into a Spring Boot REST API.

This project helped strengthen my understanding of Java, object-oriented programming, databases, Spring Boot, and REST API development. It also gave me practical experience building and testing an application that communicates with a database.

## Database Inventory

![All 19 vehicles in MySQL Workbench](database-inventory.png)

## Testing the API with Insomnia

![Successful GET request showing vehicles](all-vehicles-insomnia.png)

## Adding a Vehicle

![Successful POST request adding a Ferrari](add-vehicle-insomnia.png)