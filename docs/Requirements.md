# RideWise - Requirements Document

## Project Overview

RideWise is a console-based ride-sharing system that allows riders to request rides and drivers to provide transportation services.

The application demonstrates Object-Oriented Programming (OOP), SOLID principles, and the Strategy Design Pattern while maintaining a clean and extensible architecture.

---

# Learning Objectives

## OOP & SOLID Principles

### Single Responsibility Principle (SRP)

* RiderService manages rider operations.
* DriverService manages driver operations.
* RideService manages ride operations.
* FareStrategy handles fare calculation.

### Open Closed Principle (OCP)

The system should support adding new pricing and matching strategies without modifying existing code.

### Liskov Substitution Principle (LSP)

Any implementation of FareStrategy or RideMatchingStrategy should be interchangeable.

### Interface Segregation Principle (ISP)

Use small focused interfaces:

* FareStrategy
* RideMatchingStrategy

### Dependency Inversion Principle (DIP)

Services depend on abstractions rather than concrete implementations.

---

# Design Principles

## DRY (Don't Repeat Yourself)

Avoid duplicate ride allocation and fare calculation logic.

## KISS (Keep It Simple, Stupid)

Keep entity modeling and business logic simple and easy to understand.

## YAGNI (You Aren't Gonna Need It)

Build only the required MVP features.

## Law of Demeter

Services should communicate only with direct collaborators.

---

# Functional Requirements

## Rider Management

### Register Rider

The system should allow creation of new riders.

Input:

* Rider Name
* Rider Location

Output:

* Rider Registered Successfully

---

## Driver Management

### Register Driver

The system should allow creation of new drivers.

Input:

* Driver Name
* Driver Location
* Vehicle Type

Output:

* Driver Registered Successfully

---

## View Available Drivers

The system should display all available drivers.

Output:

* Driver ID
* Driver Name
* Vehicle Type
* Availability Status

---

## Ride Management

### Request Ride

The system should:

1. Accept Rider ID.
2. Accept Ride Distance.
3. Find a driver using RideMatchingStrategy.
4. Create a ride.
5. Calculate fare.
6. Generate a FareReceipt.

Output:

* Ride ID
* Assigned Driver
* Fare Amount

---

### Complete Ride

The system should:

1. Accept Ride ID.
2. Mark ride as COMPLETED.
3. Make driver available again.
4. Increment completed ride count.

Output:

* Ride Completed Successfully

---

### View Rides

The system should display all rides.

Output:

* Ride ID
* Rider Name
* Driver Name
* Distance
* Ride Status

---

# Ride Status Management

The following ride states must be supported:

```
REQUESTED
ASSIGNED
COMPLETED
CANCELLED
```

State Flow:

```
REQUESTED
    |
    v
ASSIGNED
   / \
  /   \
 v     v
COMPLETED   CANCELLED
```

---

# Driver Matching Strategy

## Interface

RideMatchingStrategy

### Implementations

#### NearestDriverStrategy

Assign the first available driver.

#### LeastActiveDriverStrategy

Assign the driver with the fewest completed rides.

---

# Fare Calculation Strategy

## Interface

FareStrategy

### Implementations

#### DefaultFareStrategy

Formula:

Fare = 50 + (Distance × 12)

#### PeakHourFareStrategy

Formula:

Peak Fare = Default Fare × 1.20

---

# Non-Functional Requirements

## Extensibility

New pricing strategies should be added without modifying RideService.

## Maintainability

Code should be modular and easy to understand.

## Scalability

Driver matching strategies should be easily replaceable.

## Low Coupling

Services should interact through interfaces and abstractions.

## Readability

Code should follow clean coding practices.

---

# Domain Entities

## Rider

Attributes:

* id
* name
* location

## Driver

Attributes:

* id
* name
* currentLocation
* available
* completedRides
* vehicleType

## Ride

Attributes:

* id
* rider
* driver
* distance
* status

## FareReceipt

Attributes:

* rideId
* amount
* generatedAt

---

# Expected Package Structure

```
src/
└── com/
    └── airtribe/
        └── ridewise/
            Main.java

            model/
            strategy/
            service/
            exception/
            util/
```

---

# Success Criteria

The project is considered complete when:

* Riders can be registered.
* Drivers can be registered.
* Available drivers can be viewed.
* Rides can be requested.
* Drivers are assigned through strategy implementations.
* Fare is calculated through pricing strategies.
* Ride status is tracked correctly.
* SOLID principles are followed.
* Code compiles and runs successfully.
