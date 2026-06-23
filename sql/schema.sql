CREATE DATABASE IF NOT EXISTS pawstay_db;
USE pawstay_db;

CREATE TABLE IF NOT EXISTS admins (
  admin_id INT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS owners (
  owner_id INT PRIMARY KEY AUTO_INCREMENT,
  first_name VARCHAR(100) NOT NULL,
  last_name VARCHAR(100) NOT NULL,
  contact_number VARCHAR(20) NOT NULL,
  email VARCHAR(150)
);

CREATE TABLE IF NOT EXISTS pets (
  pet_id INT PRIMARY KEY AUTO_INCREMENT,
  owner_id INT NOT NULL,
  pet_name VARCHAR(100) NOT NULL,
  pet_type VARCHAR(50) NOT NULL,
  breed VARCHAR(100),
  age INT NOT NULL,
  special_notes TEXT,
  CONSTRAINT fk_pets_owners
    FOREIGN KEY (owner_id) REFERENCES owners(owner_id)
    ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS reservations (
  reservation_id INT PRIMARY KEY AUTO_INCREMENT,
  pet_id INT NOT NULL,
  room_number VARCHAR(20) NOT NULL,
  booking_type VARCHAR(50) NOT NULL,
  stay_duration_days INT NOT NULL,
  total_cost DECIMAL(10,2) NOT NULL,
  check_in_date DATE NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'Active',
  CONSTRAINT fk_reservations_pets
    FOREIGN KEY (pet_id) REFERENCES pets(pet_id)
    ON DELETE CASCADE
);

INSERT INTO admins (username, password)
VALUES ('admin', 'admin123')
ON DUPLICATE KEY UPDATE password = VALUES(password);

