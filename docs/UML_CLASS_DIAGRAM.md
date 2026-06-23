# PawStay UML Class Diagram

```mermaid
classDiagram
    class CRUDOperable {
        <<interface>>
        +addRecord()
        +viewRecords()
        +searchRecord()
        +updateRecord()
        +deleteRecord()
    }

    class BaseAccommodation {
        <<abstract>>
        -String roomNumber
        -String bookingType
        +getRoomSummary() String
        +computeCost(int days)* double
    }

    class StandardSuite {
        +computeCost(int days) double
    }

    class LuxuryPetSuite {
        -String[] amenities
        +getAmenities() String[]
        +computeCost(int days) double
    }

    class DatabaseConnection {
        +getConnection() Connection
    }

    class Owner
    class Pet
    class ReservationRecord
    class AuthService
    class OwnerPetService
    class ReservationService
    class PawStayApp
    class LoginFrame
    class MainFrame

    BaseAccommodation <|-- StandardSuite
    BaseAccommodation <|-- LuxuryPetSuite
    CRUDOperable <|.. OwnerPetService
    CRUDOperable <|.. ReservationService
    OwnerPetService --> DatabaseConnection
    ReservationService --> DatabaseConnection
    AuthService --> DatabaseConnection
    PawStayApp --> LoginFrame
    LoginFrame --> MainFrame
```

