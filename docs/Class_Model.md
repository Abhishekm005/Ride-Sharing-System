## Class Model

### Domain Model

```
+------------------+
|      Rider       |
+------------------+
| - id             |
| - name           |
| - location       |
+------------------+

          1
          |
          |
          *
+----------------------+
|         Ride         |
+----------------------+
| - id                 |
| - rider              |
| - driver             |
| - distance           |
| - status             |
+----------------------+
          *
          |
          |
          1

+--------------------------+
|          Driver          |
+--------------------------+
| - id                     |
| - name                   | 
| - currentLocation        |
| - available              |
| - completedRides         |
| - vehicleType            |
+--------------------------+

+--------------------------+
|       FareReceipt        |
+--------------------------+
| - rideId                |
| - amount                |
| - generatedAt           |
+--------------------------+
```

### Relationships

* One Rider can have multiple Rides.
* One Driver can complete multiple Rides.
* Each Ride belongs to one Rider and one Driver.
* Each Ride generates one FareReceipt.
* Driver uses VehicleType enum.
* Ride uses RideStatus enum.

### Service Layer Model

```
Main
 |
 v
RideService
 |
 +-------------------+
 |                   |
 v                   v
RiderService    DriverService
 |
 +-------------------+
 |
 v
Strategies
 |
 +---------------------------+
 |                           |
 v                           v
RideMatchingStrategy    FareStrategy
 |
 |                           |
 +---- NearestDriver         +---- DefaultFare
 |
 +---- LeastActiveDriver     +---- PeakHourFare
```

### Enum Model

#### RideStatus

```
REQUESTED
ASSIGNED
COMPLETED
CANCELLED
```

#### VehicleType

```
BIKE
AUTO
CAR
```
