# PawStay ERD

```mermaid
erDiagram
    admins {
        INT admin_id PK
        VARCHAR username UK
        VARCHAR password
    }

    owners {
        INT owner_id PK
        VARCHAR first_name
        VARCHAR last_name
        VARCHAR contact_number
        VARCHAR email
    }

    pets {
        INT pet_id PK
        INT owner_id FK
        VARCHAR pet_name
        VARCHAR pet_type
        VARCHAR breed
        INT age
        TEXT special_notes
    }

    reservations {
        INT reservation_id PK
        INT pet_id FK
        VARCHAR room_number
        VARCHAR booking_type
        INT stay_duration_days
        DECIMAL total_cost
        DATE check_in_date
        VARCHAR status
    }

    owners ||--o{ pets : owns
    pets ||--o{ reservations : has
```

