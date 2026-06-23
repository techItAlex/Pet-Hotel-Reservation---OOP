package service;

import accommodation.BaseAccommodation;
import accommodation.LuxuryPetSuite;
import accommodation.StandardSuite;
import db.DatabaseConnection;
import interfaces.CRUDOperable;

import javax.swing.table.DefaultTableModel;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Pet;

public class OwnerPetService implements CRUDOperable {
    public void registerOwnerPetReservation(
            String firstName,
            String lastName,
            String contactNumber,
            String email,
            String petName,
            String petType,
            String breed,
            int age,
            String specialNotes,
            String roomNumber,
            String bookingType,
            Date checkInDate,
            int stayDurationDays
    ) {
        String ownerSql = "INSERT INTO owners (first_name, last_name, contact_number, email) VALUES (?, ?, ?, ?)";
        String petSql = "INSERT INTO pets (owner_id, pet_name, pet_type, breed, age, special_notes) VALUES (?, ?, ?, ?, ?, ?)";
        String reservationSql = "INSERT INTO reservations (pet_id, room_number, booking_type, stay_duration_days, total_cost, check_in_date, status) VALUES (?, ?, ?, ?, ?, ?, 'Active')";

        PreparedStatement ownerStmt = null;
        PreparedStatement petStmt = null;
        PreparedStatement reservationStmt = null;
        ResultSet ownerKeys = null;
        ResultSet petKeys = null;

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            ownerStmt = conn.prepareStatement(ownerSql, Statement.RETURN_GENERATED_KEYS);
            ownerStmt.setString(1, firstName);
            ownerStmt.setString(2, lastName);
            ownerStmt.setString(3, contactNumber);
            ownerStmt.setString(4, emptyToNull(email));
            ownerStmt.executeUpdate();
            ownerKeys = ownerStmt.getGeneratedKeys();
            if (!ownerKeys.next()) {
                throw new SQLException("Owner ID was not generated.");
            }
            int ownerId = ownerKeys.getInt(1);

            petStmt = conn.prepareStatement(petSql, Statement.RETURN_GENERATED_KEYS);
            petStmt.setInt(1, ownerId);
            petStmt.setString(2, petName);
            petStmt.setString(3, petType);
            petStmt.setString(4, emptyToNull(breed));
            petStmt.setInt(5, age);
            petStmt.setString(6, emptyToNull(specialNotes));
            petStmt.executeUpdate();
            petKeys = petStmt.getGeneratedKeys();
            if (!petKeys.next()) {
                throw new SQLException("Pet ID was not generated.");
            }
            int petId = petKeys.getInt(1);

            BaseAccommodation accommodation = "Luxury Pet Suite".equals(bookingType)
                    ? new LuxuryPetSuite(roomNumber)
                    : new StandardSuite(roomNumber);
            BigDecimal totalCost = BigDecimal.valueOf(accommodation.computeCost(stayDurationDays));

            reservationStmt = conn.prepareStatement(reservationSql);
            reservationStmt.setInt(1, petId);
            reservationStmt.setString(2, roomNumber);
            reservationStmt.setString(3, accommodation.getBookingType());
            reservationStmt.setInt(4, stayDurationDays);
            reservationStmt.setBigDecimal(5, totalCost);
            reservationStmt.setDate(6, checkInDate);
            reservationStmt.executeUpdate();

            conn.commit();
        } catch (SQLException e) {
            throw new RuntimeException("Unable to save owner, pet, and reservation.", e);
        } finally {
            closeQuietly(petKeys);
            closeQuietly(ownerKeys);
            closeQuietly(reservationStmt);
            closeQuietly(petStmt);
            closeQuietly(ownerStmt);
        }
    }

    public DefaultTableModel ownersTableModel() {
        return queryToTable(
                "SELECT owner_id, first_name, last_name, contact_number, email FROM owners ORDER BY owner_id DESC",
                new String[]{"Owner ID", "First Name", "Last Name", "Contact", "Email"}
        );
    }

    public DefaultTableModel petsTableModel() {
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Pet ID", "Owner ID", "Pet Name", "Type", "Breed", "Age", "Care Notes"}, 0);
        List<Pet> pets = loadPetsAsList();
        for (Pet pet : pets) {
            model.addRow(new Object[]{
                    pet.getPetId(),
                    pet.getOwnerId(),
                    pet.getPetName(),
                    pet.getPetType(),
                    pet.getBreed(),
                    pet.getAge(),
                    pet.getSpecialNotes()
            });
        }
        return model;
    }

    public List<Pet> loadPetsAsList() {
        String sql = "SELECT pet_id, owner_id, pet_name, pet_type, breed, age, special_notes FROM pets ORDER BY pet_id DESC";
        ArrayList<Pet> pets = new ArrayList<>();
        ResultSet rs = null;
        PreparedStatement stmt = null;

        try (Connection conn = DatabaseConnection.getConnection()) {
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next()) {
                pets.add(new Pet(
                        rs.getInt("pet_id"),
                        rs.getInt("owner_id"),
                        rs.getString("pet_name"),
                        rs.getString("pet_type"),
                        rs.getString("breed"),
                        rs.getInt("age"),
                        rs.getString("special_notes")
                ));
            }
            return pets;
        } catch (SQLException e) {
            throw new RuntimeException("Unable to load pets into ArrayList.", e);
        } finally {
            closeQuietly(rs);
            closeQuietly(stmt);
        }
    }

    public DefaultTableModel search(String term) {
        String sql = "SELECT r.reservation_id, p.pet_name, CONCAT(o.first_name, ' ', o.last_name) AS owner_name, r.room_number, " +
                "r.booking_type, r.stay_duration_days, r.total_cost, r.check_in_date, r.status " +
                "FROM reservations r JOIN pets p ON r.pet_id = p.pet_id JOIN owners o ON p.owner_id = o.owner_id " +
                "WHERE o.last_name LIKE ? OR p.pet_name LIKE ? OR r.reservation_id = ? ORDER BY r.reservation_id DESC";
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Reservation ID", "Pet", "Owner", "Room", "Booking Type", "Days", "Cost", "Check-in", "Status"}, 0);
        ResultSet rs = null;
        PreparedStatement stmt = null;

        try (Connection conn = DatabaseConnection.getConnection()) {
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + term + "%");
            stmt.setString(2, "%" + term + "%");
            stmt.setInt(3, parseSearchId(term));
            rs = stmt.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("reservation_id"),
                        rs.getString("pet_name"),
                        rs.getString("owner_name"),
                        rs.getString("room_number"),
                        rs.getString("booking_type"),
                        rs.getInt("stay_duration_days"),
                        rs.getBigDecimal("total_cost"),
                        rs.getDate("check_in_date"),
                        rs.getString("status")
                });
            }
            return model;
        } catch (SQLException e) {
            throw new RuntimeException("Search failed.", e);
        } finally {
            closeQuietly(rs);
            closeQuietly(stmt);
        }
    }

    private DefaultTableModel queryToTable(String sql, String[] columns) {
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        ResultSet rs = null;
        PreparedStatement stmt = null;

        try (Connection conn = DatabaseConnection.getConnection()) {
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            int columnCount = columns.length;
            while (rs.next()) {
                Object[] row = new Object[columnCount];
                for (int i = 0; i < columnCount; i++) {
                    row[i] = rs.getObject(i + 1);
                }
                model.addRow(row);
            }
            return model;
        } catch (SQLException e) {
            throw new RuntimeException("Unable to load records.", e);
        } finally {
            closeQuietly(rs);
            closeQuietly(stmt);
        }
    }

    private int parseSearchId(String term) {
        try {
            return Integer.parseInt(term);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private String emptyToNull(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }

    private void closeQuietly(AutoCloseable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception ignored) {
            }
        }
    }

    @Override
    public void addRecord() {
    }

    @Override
    public void viewRecords() {
    }

    @Override
    public void searchRecord() {
    }

    @Override
    public void updateRecord() {
    }

    @Override
    public void deleteRecord() {
    }
}
