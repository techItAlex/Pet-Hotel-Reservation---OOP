package service;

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

public class ReservationService implements CRUDOperable {
    public DefaultTableModel reservationsTableModel() {
        String sql = "SELECT r.reservation_id, p.pet_name, CONCAT(o.first_name, ' ', o.last_name) AS owner_name, r.room_number, " +
                "r.booking_type, r.stay_duration_days, r.total_cost, r.check_in_date, r.status " +
                "FROM reservations r JOIN pets p ON r.pet_id = p.pet_id JOIN owners o ON p.owner_id = o.owner_id " +
                "ORDER BY r.reservation_id DESC";
        return query(sql, new String[]{"Reservation ID", "Pet", "Owner", "Room", "Booking Type", "Days", "Cost", "Check-in", "Status"});
    }

    public DefaultTableModel dailyCareManifest() {
        String sql = "SELECT r.room_number, p.pet_name, p.pet_type, CONCAT(o.first_name, ' ', o.last_name) AS owner_name, " +
                "r.booking_type, r.stay_duration_days, r.total_cost, p.special_notes " +
                "FROM reservations r JOIN pets p ON r.pet_id = p.pet_id JOIN owners o ON p.owner_id = o.owner_id " +
                "WHERE r.status = 'Active' AND r.check_in_date = CURDATE() ORDER BY r.room_number";
        return query(sql, new String[]{"Room", "Pet", "Type", "Owner", "Booking Type", "Days", "Cost", "Care Notes"});
    }

    public DefaultTableModel loadEditableReservation(int reservationId) {
        String sql = "SELECT r.reservation_id, o.first_name, o.last_name, o.contact_number, o.email, p.breed, p.age, " +
                "p.special_notes, r.stay_duration_days, r.status, r.booking_type, r.room_number " +
                "FROM reservations r JOIN pets p ON r.pet_id = p.pet_id JOIN owners o ON p.owner_id = o.owner_id " +
                "WHERE r.reservation_id = ?";
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Reservation ID", "First Name", "Last Name", "Contact", "Email", "Breed", "Age", "Care Notes", "Days", "Status", "Booking Type", "Room"}, 0);
        ResultSet rs = null;
        PreparedStatement stmt = null;

        try (Connection conn = DatabaseConnection.getConnection()) {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, reservationId);
            rs = stmt.executeQuery();
            if (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("reservation_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("contact_number"),
                        rs.getString("email"),
                        rs.getString("breed"),
                        rs.getInt("age"),
                        rs.getString("special_notes"),
                        rs.getInt("stay_duration_days"),
                        rs.getString("status"),
                        rs.getString("booking_type"),
                        rs.getString("room_number")
                });
            }
            return model;
        } catch (SQLException e) {
            throw new RuntimeException("Unable to load reservation.", e);
        } finally {
            closeQuietly(rs);
            closeQuietly(stmt);
        }
    }

    public void updateReservationDetails(
            int reservationId,
            String firstName,
            String lastName,
            String contact,
            String email,
            String breed,
            int age,
            String notes,
            int stayDays,
            String status
    ) {
        String sql = "UPDATE owners o JOIN pets p ON p.owner_id = o.owner_id JOIN reservations r ON r.pet_id = p.pet_id " +
                "SET o.first_name = ?, o.last_name = ?, o.contact_number = ?, o.email = ?, p.breed = ?, p.age = ?, " +
                "p.special_notes = ?, r.stay_duration_days = ?, r.total_cost = ?, r.status = ? WHERE r.reservation_id = ?";
        PreparedStatement stmt = null;

        try (Connection conn = DatabaseConnection.getConnection()) {
            String type = bookingTypeFor(reservationId);
            BigDecimal total = BigDecimal.valueOf("Luxury Pet Suite".equals(type)
                    ? new LuxuryPetSuite("").computeCost(stayDays)
                    : new StandardSuite("").computeCost(stayDays));
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setString(3, contact);
            stmt.setString(4, email);
            stmt.setString(5, breed);
            stmt.setInt(6, age);
            stmt.setString(7, notes);
            stmt.setInt(8, stayDays);
            stmt.setBigDecimal(9, total);
            stmt.setString(10, status);
            stmt.setInt(11, reservationId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Unable to update reservation.", e);
        } finally {
            closeQuietly(stmt);
        }
    }

    public void cancelReservation(int reservationId) {
        String sql = "UPDATE reservations SET status = 'Cancelled' WHERE reservation_id = ?";
        PreparedStatement stmt = null;

        try (Connection conn = DatabaseConnection.getConnection()) {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, reservationId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Unable to cancel reservation.", e);
        } finally {
            closeQuietly(stmt);
        }
    }

    public void hardDeleteReservation(int reservationId) {
        String sql = "DELETE FROM reservations WHERE reservation_id = ?";
        PreparedStatement stmt = null;

        try (Connection conn = DatabaseConnection.getConnection()) {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, reservationId);
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new RuntimeException("No reservation found for that ID.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Unable to delete reservation.", e);
        } finally {
            closeQuietly(stmt);
        }
    }

    private String bookingTypeFor(int reservationId) throws SQLException {
        String sql = "SELECT booking_type FROM reservations WHERE reservation_id = ?";
        ResultSet rs = null;
        PreparedStatement stmt = null;

        try (Connection conn = DatabaseConnection.getConnection()) {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, reservationId);
            rs = stmt.executeQuery();
            return rs.next() ? rs.getString("booking_type") : "Standard Suite";
        } finally {
            closeQuietly(rs);
            closeQuietly(stmt);
        }
    }

    private DefaultTableModel query(String sql, String[] columns) {
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        ResultSet rs = null;
        PreparedStatement stmt = null;

        try (Connection conn = DatabaseConnection.getConnection()) {
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next()) {
                Object[] row = new Object[columns.length];
                for (int i = 0; i < columns.length; i++) {
                    row[i] = rs.getObject(i + 1);
                }
                model.addRow(row);
            }
            return model;
        } catch (SQLException e) {
            throw new RuntimeException("Unable to query reservations.", e);
        } finally {
            closeQuietly(rs);
            closeQuietly(stmt);
        }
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
