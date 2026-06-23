# PawStay Project Documentation

## Overview

PawStay is a Java Swing desktop application for pet hotel staff. It manages admin login, owner records, pet records, room reservations, reservation updates, cancellation, and the Daily Care Manifest report.

## OOP Concepts Used

- Abstraction: `CRUDOperable` and `BaseAccommodation`
- Encapsulation: private fields with getters/setters in model classes
- Inheritance: `StandardSuite` and `LuxuryPetSuite` extend `BaseAccommodation`
- Polymorphism: each accommodation type overrides `computeCost(int days)`
- Exception handling: database and numeric-input failures are handled with `try-catch`
- Collections: `OwnerPetService.loadPetsAsList()` loads pet records into an `ArrayList<Pet>` before displaying them in the pets table

## Modules

- Login Module
- Main Menu Module
- Owner & Pet Registration
- View All Records
- Search Record
- Update Record / Care Notes Modifier
- Delete / Cancel Reservation
- Daily Care Manifest

## Delete Behavior

The system supports two delete-related actions:

- Soft delete / cancellation: marks a reservation as `Cancelled` so history is preserved.
- Hard delete: permanently removes a reservation row from the `reservations` table after confirmation.

## Database

Database name: `pawstay_db`

Tables:

- `admins`
- `owners`
- `pets`
- `reservations`

Run `sql/schema.sql` before launching the app.

## Demo Flow

1. Sign in using `admin / admin123`.
2. Register an owner, pet, and reservation.
3. View owners, pets, and reservations.
4. Search by owner last name, pet name, or reservation ID.
5. Update care notes and reservation status.
6. Cancel a reservation.
7. Generate the Daily Care Manifest.
