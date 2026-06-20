# SOLID Reflection - RideWise

## Overview

During the development of RideWise, I applied the SOLID principles to create a modular, maintainable, and extensible ride-sharing system.

The project uses service-layer architecture, strategy pattern, dependency injection, and clean separation of responsibilities.

---

# S — Single Responsibility Principle (SRP)

## Definition

A class should have only one reason to change.

## Application in RideWise

### RiderService

Responsible only for rider-related operations.

Examples:

* Register Rider
* Get Rider By ID

### DriverService

Responsible only for driver-related operations.

Examples:

* Register Driver
* Get Available Drivers
* Update Driver Availability

### RideService

Responsible only for ride management.

Examples:

* Request Ride
* Complete Ride
* View Rides

### FareStrategy

Responsible only for fare calculation.

### Result

Business logic is separated into focused classes, making the code easier to understand and maintain.

---

# O — Open Closed Principle (OCP)

## Definition

Software entities should be open for extension but closed for modification.

## Application in RideWise

The project uses the Strategy Pattern for:

### Driver Matching

```
RideMatchingStrategy
 ├── NearestDriverStrategy
 └── LeastActiveDriverStrategy
```

### Fare Calculation

```
FareStrategy
 ├── DefaultFareStrategy
 └── PeakHourFareStrategy
```

If a new strategy is required, a new implementation can be created without modifying RideService.

Example:

```
NightFareStrategy
FestivalFareStrategy
RatingBasedDriverStrategy
```

### Result

The system can grow without changing existing business logic.

---

# L — Liskov Substitution Principle (LSP)

## Definition

Derived classes should be replaceable with their base type.

## Application in RideWise

RideService depends on interfaces instead of concrete implementations.

Example:

```
FareStrategy fareStrategy =
        new DefaultFareStrategy();
```

can be replaced with:

```
FareStrategy fareStrategy =
        new PeakHourFareStrategy();
```

without changing RideService.

Similarly:


RideMatchingStrategy strategy =
        new NearestDriverStrategy();
```

can be replaced with:

```
RideMatchingStrategy strategy =
        new LeastActiveDriverStrategy();
```

### Result

All strategy implementations remain interchangeable.

---

# I — Interface Segregation Principle (ISP)

## Definition

Clients should not be forced to depend on methods they do not use.

## Application in RideWise

Small focused interfaces were created.

### RideMatchingStrategy


Driver findDriver(
        Rider rider,
        List<Driver> drivers
);
```

### FareStrategy


double calculateFare(Ride ride);
```

Each interface contains only one responsibility.

### Result

Classes implement only the behavior they actually need.

---

# D — Dependency Inversion Principle (DIP)

## Definition

High-level modules should depend on abstractions, not concrete implementations.

## Application in RideWise

RideService depends on interfaces:


private final RideMatchingStrategy matchingStrategy;

private final FareStrategy fareStrategy;
```

Strategies are injected through the constructor.


public RideService(
        RiderService riderService,
        DriverService driverService,
        RideMatchingStrategy matchingStrategy,
        FareStrategy fareStrategy
)
```

### Result

RideService remains independent of specific matching or pricing algorithms.

---

# Additional Design Principles

## DRY (Don't Repeat Yourself)

Common ride allocation logic is centralized in RideService.

Fare calculation logic is encapsulated inside strategy implementations.

---

## KISS (Keep It Simple, Stupid)

The project uses simple entities:

* Rider
* Driver
* Ride
* FareReceipt

No unnecessary complexity was introduced.

---

## YAGNI (You Aren't Gonna Need It)

Only the required MVP features were implemented.

Examples not included:

* Payment Gateway
* GPS Tracking
* Database Integration
* Notifications

These can be added later when needed.

---

## Law of Demeter

Services communicate directly with their collaborators.

Example:


rideService
        -> driverService

rideService
        -> riderService
```

Deep method chaining was avoided.

---

# Key Learnings

Through this project I learned:

* How to apply SOLID principles in a real project.
* How to design extensible systems using Strategy Pattern.
* How Dependency Injection improves flexibility.
* How to separate concerns using service-layer architecture.
* How to write maintainable and scalable object-oriented code.

---

# Conclusion

The RideWise project successfully demonstrates the practical application of SOLID principles and clean architecture concepts.

The use of Strategy Pattern, constructor-based dependency injection, and service-layer separation makes the system modular, maintainable, and easy to extend in the future.
