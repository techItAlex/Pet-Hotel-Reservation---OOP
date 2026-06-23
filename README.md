# PawStay - Pet Hotel Reservation System

Java Swing + MySQL desktop application built from the PawStay PRD.

## Project Structure

- `src/main/PawStayApp.java` - application entry point
- `src/db/DatabaseConnection.java` - JDBC connection helper
- `src/interfaces/CRUDOperable.java` - required CRUD abstraction
- `src/model/` - owner, pet, and reservation data classes
- `src/accommodation/` - abstract accommodation class plus standard/luxury implementations
- `src/service/` - authentication and database service classes
- `src/ui/` - Swing frames and feature panels
- `sql/schema.sql` - MySQL database setup script
- `lib/` - place `mysql-connector-j-x.x.x.jar` here before compiling/running

## Setup

1. Install MySQL and start the server.
2. Run `sql/schema.sql` in MySQL Workbench or the MySQL CLI.
3. Download MySQL Connector/J and place the JAR in `lib/`.
4. Update credentials in `src/db/DatabaseConnection.java` if your local MySQL root password is not empty.

Default login:

- Username: `admin`
- Password: `admin123`

## Compile and Run

From this folder, after adding the connector JAR:

```powershell
javac -cp "lib\mysql-connector-j-x.x.x.jar" -d out (Get-ChildItem -Recurse src\*.java).FullName
java -cp "out;lib\mysql-connector-j-x.x.x.jar" main.PawStayApp
```

Replace `mysql-connector-j-x.x.x.jar` with the exact JAR filename you placed in `lib`.

