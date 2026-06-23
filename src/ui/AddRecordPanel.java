package ui;

import service.OwnerPetService;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import java.sql.Date;

public class AddRecordPanel extends JPanel {
    private final OwnerPetService service;
    private final JLabel errorLabel = Theme.errorLabel();
    private final JTextField firstName;
    private final JTextField lastName;
    private final JTextField contact;
    private final JTextField email;
    private final JTextField petName;
    private final JComboBox<String> petType;
    private final JTextField breed;
    private final JTextField age;
    private final JTextField notes;
    private final JTextField roomNumber;
    private final JComboBox<String> bookingType;
    private final JTextField checkInDate;
    private final JTextField stayDays;
    private final JTextField totalCost;

    public AddRecordPanel(OwnerPetService service) {
        this.service = service;
        setLayout(new BorderLayout(0, 12));
        setBackground(Theme.CREAM);
        Theme.pad(this);
        add(Theme.heading("Owner & Pet Registration"), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Theme.CREAM);
        firstName = FormSupport.field(form, "First Name", 0);
        lastName = FormSupport.field(form, "Last Name", 1);
        contact = FormSupport.field(form, "Contact Number", 2);
        email = FormSupport.field(form, "Email", 3);
        petName = FormSupport.field(form, "Pet Name", 4);
        petType = FormSupport.combo(form, "Pet Type", new String[]{"Dog", "Cat", "Bird", "Other"}, 5);
        breed = FormSupport.field(form, "Breed", 6);
        age = FormSupport.field(form, "Age", 7);
        notes = FormSupport.field(form, "Special Notes", 8);
        roomNumber = FormSupport.field(form, "Room Number", 9);
        bookingType = FormSupport.combo(form, "Booking Type", new String[]{"Standard Suite", "Luxury Pet Suite"}, 10);
        checkInDate = FormSupport.field(form, "Check-in Date (YYYY-MM-DD)", 11);
        stayDays = FormSupport.field(form, "Stay Duration Days", 12);
        totalCost = FormSupport.field(form, "Computed Total Cost", 13);
        totalCost.setEditable(false);
        stayDays.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                updateTotal();
            }
        });
        bookingType.addActionListener(e -> updateTotal());

        JButton save = Theme.primaryButton("Save Reservation");
        save.addActionListener(e -> save());
        form.add(save, FormSupport.constraints(1, 14));
        form.add(errorLabel, FormSupport.constraints(1, 15));
        add(form, BorderLayout.CENTER);
    }

    private void updateTotal() {
        try {
            int days = Integer.parseInt(stayDays.getText().trim());
            double rate = "Luxury Pet Suite".equals(bookingType.getSelectedItem()) ? 1200.0 : 500.0;
            totalCost.setText(String.format("%.2f", rate * days));
        } catch (NumberFormatException e) {
            totalCost.setText("");
        }
    }

    private void save() {
        try {
            validateRequired();
            int parsedAge = Integer.parseInt(age.getText().trim());
            int parsedDays = Integer.parseInt(stayDays.getText().trim());
            if (parsedAge <= 0 || parsedDays < 1) {
                errorLabel.setText("Age must be positive and stay duration must be at least 1.");
                return;
            }
            service.registerOwnerPetReservation(
                    firstName.getText().trim(),
                    lastName.getText().trim(),
                    contact.getText().trim(),
                    email.getText().trim(),
                    petName.getText().trim(),
                    String.valueOf(petType.getSelectedItem()),
                    breed.getText().trim(),
                    parsedAge,
                    notes.getText().trim(),
                    roomNumber.getText().trim(),
                    String.valueOf(bookingType.getSelectedItem()),
                    Date.valueOf(checkInDate.getText().trim()),
                    parsedDays
            );
            errorLabel.setText(" ");
            JOptionPane.showMessageDialog(this, "Reservation saved successfully.");
        } catch (NumberFormatException e) {
            errorLabel.setText("Age and stay duration must be numeric.");
        } catch (IllegalArgumentException e) {
            errorLabel.setText(e.getMessage());
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void validateRequired() {
        JTextField[] required = {firstName, lastName, contact, petName, age, roomNumber, checkInDate, stayDays};
        for (JTextField field : required) {
            if (field.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Please complete all required fields.");
            }
        }
        if (!contact.getText().trim().matches("\\d+")) {
            throw new IllegalArgumentException("Contact number must contain numbers only.");
        }
    }
}
