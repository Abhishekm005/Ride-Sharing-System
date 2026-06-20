# RideWise - Modular Ride Sharing System

## Overview

RideWise is a console-based ride-sharing application developed using Core Java
and Object-Oriented Programming principles.

The system allows riders to request rides, drivers to register and accept rides,
and calculates fares using pluggable pricing strategies. The project follows SOLID principles 
and uses the Strategy Design Pattern to make the system easily extensible and maintainable.

---

## Features

* Register Riders
* Register Drivers
* View Available Drivers
* Request Ride
* Driver Matching using Strategy Pattern
* Fare Calculation using Strategy Pattern
* Complete Ride
* Track Ride Status
* Generate Fare Receipt
* Exception Handling

---

## Technologies Used

* Java 26
* IntelliJ IDEA
* Object-Oriented Programming (OOP)
* SOLID Principles
* Strategy Design Pattern
* Collections Framework (ArrayList)

---

## Project Structure

src/
└── com/
└── airtribe/
└── ridewise/
├── Main.java
├── model/
│ ├── Rider.java
│ ├── Driver.java
│ ├── Ride.java
│ ├── FareReceipt.java
│ ├── RideStatus.java
│ └── VehicleType.java
├── strategy/
│ ├── RideMatchingStrategy.java
│ ├── NearestDriverStrategy.java
│ ├── LeastActiveDriverStrategy.java
│ ├── FareStrategy.java
│ ├── DefaultFareStrategy.java
│ └── PeakHourFareStrategy.java
├── service/
│ ├── RiderService.java
│ ├── DriverService.java
│ └── RideService.java
├── exception/
│ └── NoDriverAvailableException.java
└── util/
└── IdGenerator.java

---

## Design Patterns Used

### Strategy Pattern

Used for:

1. Driver Matching

* NearestDriverStrategy
* LeastActiveDriverStrategy

2. Fare Calculation

* DefaultFareStrategy
* PeakHourFareStrategy

Benefits:

* Easy to add new strategies
* Open for extension
* Follows OCP

---

## SOLID Principles Applied

### SRP (Single Responsibility Principle)

* RiderService manages riders
* DriverService manages drivers
* RideService manages rides

### OCP (Open Closed Principle)

New fare and matching strategies can be added without modifying existing code.

### LSP (Liskov Substitution Principle)

Any FareStrategy or RideMatchingStrategy implementation can replace another.

### ISP (Interface Segregation Principle)

Small focused interfaces:

* FareStrategy
* RideMatchingStrategy

### DIP (Dependency Inversion Principle)

RideService depends on abstractions rather than concrete implementations.

---

## Ride Lifecycle

REQUESTED
↓
ASSIGNED
↓
COMPLETED

OR

REQUESTED
↓
ASSIGNED
↓
CANCELLED

---

## Fare Calculation

### Default Fare Strategy

Formula:

Fare = 50 + (Distance × 12)

Example:

Distance = 10 KM

Fare = 50 + (10 × 12)
Fare = ₹170

---

### Peak Hour Fare Strategy

Formula:

Peak Fare = Default Fare × 1.2

Example:

₹170 × 1.2 = ₹204

---

## How to Run

1. Clone the repository.

2. Open project in IntelliJ IDEA.

3. Ensure JDK 26 is configured.

4. Mark src as Sources Root.

5. Run:

Main.java

---

## Sample Menu

===== RideWise =====

1. Add Rider
2. Add Driver
3. View Available Drivers
4. Request Ride
5. Complete Ride
6. View Rides
7. Exit

---

## Future Enhancements

* Repository Layer
* Driver Ratings
* Rider Ratings
* Ride Cancellation
* Multiple Vehicle Pricing
* GPS-based Nearest Driver Matching
* Payment Integration
* Database Support (MySQL)

---

## Learning Outcomes

* OOP Design
* SOLID Principles
* Strategy Pattern
* Dependency Injection
* Layered Architecture
* Exception Handling
* Clean Code Practices

---

