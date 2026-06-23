package ui;

import service.ReservationService;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;

public class CancelReservationPanel extends JPanel {
    private final ReservationService service;
    private final JTextField reservationId = new JTextField(12);
    private final JLabel errorLabel = Theme.errorLabel();

    public CancelReservationPanel(ReservationService service) {
        this.service = service;
        setLayout(new BorderLayout(0, 12));
        setBackground(Theme.CREAM);
        Theme.pad(this);
        add(Theme.heading("Delete / Cancel Reservation"), BorderLayout.NORTH);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controls.setBackground(Theme.CREAM);
        Theme.styleField(reservationId);
        JButton cancel = Theme.primaryButton("Cancel Reservation");
        cancel.addActionListener(e -> cancelReservation());
        JButton hardDelete = Theme.secondaryButton("Hard Delete Reservation");
        hardDelete.addActionListener(e -> hardDeleteReservation());
        controls.add(Theme.label("Reservation ID"));
        controls.add(reservationId);
        controls.add(cancel);
        controls.add(hardDelete);
        add(controls, BorderLayout.CENTER);
        add(errorLabel, BorderLayout.SOUTH);
    }

    private void cancelReservation() {
        try {
            int id = Integer.parseInt(reservationId.getText().trim());
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to cancel this reservation? This cannot be undone.",
                    "Confirm Cancellation",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                service.cancelReservation(id);
                errorLabel.setText(" ");
                JOptionPane.showMessageDialog(this, "Reservation cancelled.");
            }
        } catch (NumberFormatException e) {
            errorLabel.setText("Reservation ID must be numeric.");
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Cancellation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hardDeleteReservation() {
        try {
            int id = Integer.parseInt(reservationId.getText().trim());
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "This will permanently delete the reservation row from the database. Continue?",
                    "Confirm Hard Delete",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                service.hardDeleteReservation(id);
                errorLabel.setText(" ");
                JOptionPane.showMessageDialog(this, "Reservation permanently deleted.");
            }
        } catch (NumberFormatException e) {
            errorLabel.setText("Reservation ID must be numeric.");
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Delete Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
