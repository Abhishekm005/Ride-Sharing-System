# Object Relationship Document

# RideWise - Object Relationships

## Overview

This document explains the relationships between the core objects in the RideWise ride-sharing system.

The project follows a layered architecture where entities represent domain objects, services manage business logic,
and strategies provide extensible behavior.

---

# Domain Object Relationships

## Rider ↔ Ride

### Relationship

One Rider can create multiple Rides.

Rider (1)
    |
    |
    | creates
    |
    v
Ride (*)
```

### Example

```text id="r2a8vn"
Rider: Abhishek

Ride 1
Ride 2
Ride 3
```

A single rider may request many rides over time.

---

## Driver ↔ Ride

### Relationship

One Driver can serve multiple Rides.

Driver (1)
    |
    |
    | serves
    |
    v
Ride (*)
```

### Example

Driver Rahul

Ride 101
Ride 102
Ride 103
```

A driver becomes available again after completing a ride.

---

## Ride ↔ Rider

### Relationship

Each Ride belongs to exactly one Rider.

```
Ride
 |
 +---- Rider
```

### Example

```
Ride 101
    |
    +---- Abhishek
```

---

## Ride ↔ Driver

### Relationship

Each Ride is assigned exactly one Driver.

```
Ride
 |
 +---- Driver
```

### Example

```
Ride 101
    |
    +---- Rahul
```

---

## Ride ↔ RideStatus

### Relationship

Each Ride contains a RideStatus.

```
Ride
 |
 +---- RideStatus
```

### Possible States

REQUESTED
ASSIGNED
COMPLETED
CANCELLED
```

---

## Driver ↔ VehicleType

### Relationship

Each Driver has one VehicleType.

```
Driver
 |
 +---- VehicleType
```

### Values

BIKE
AUTO
CAR
```

---

## Ride ↔ FareReceipt

### Relationship

One Ride generates one FareReceipt.

```
Ride (1)
   |
   |
   v
FareReceipt (1)
```

### Example

```
Ride 101
    |
    +---- Fare Receipt
            Amount = ₹170
```

---

# Service Relationships

## RideService ↔ RiderService

### Dependency

RideService uses RiderService to fetch rider information.

```
RideService
     |
     +---- RiderService
```

Example:

```
riderService.getRiderById(id);
```

---

## RideService ↔ DriverService

### Dependency

RideService uses DriverService to find available drivers.

```
RideService
     |
     +---- DriverService
```

Example:

```
driverService.getAvailableDrivers();
```

---

# Strategy Relationships

## RideService ↔ RideMatchingStrategy

### Dependency

RideService delegates driver allocation to a strategy.

```
RideService
     |
     +---- RideMatchingStrategy
```

Implementations:

```
NearestDriverStrategy
LeastActiveDriverStrategy
```

---

## RideService ↔ FareStrategy

### Dependency

RideService delegates fare calculation to a strategy.

```
RideService
     |
     +---- FareStrategy
```

Implementations:

```
DefaultFareStrategy
PeakHourFareStrategy
```

---

# Complete Object Relationship Diagram


                 Rider
                   |
                   |
                   v
                 Ride
               /      \
              /        \
             v          v
         Driver      FareReceipt
            |
            |
            v
      VehicleType


Ride
 |
 +---- RideStatus
```

---

# Service Interaction Diagram

Main
 |
 v
RideService
 |
 +----------------------+
 |                      |
 v                      v
RiderService      DriverService
 |
 |
 v
Strategies
 |
 +-----------------------------+
 |                             |
 v                             v
RideMatchingStrategy      FareStrategy
```

---

# Ride Lifecycle


Rider Requests Ride
        |
        v
Ride Created
        |
        v
Driver Assigned
        |
        v
Fare Calculated
        |
        v
Ride Completed
```

---

# Key Takeaways

* Rider and Driver are core domain entities.
* Ride acts as the central object connecting the system.
* FareReceipt is generated from Ride information.
* RideService coordinates the booking process.
* Strategy interfaces provide extensibility.
* Object relationships are kept simple and loosely coupled.
* The design follows SOLID principles and clean architecture practices.
