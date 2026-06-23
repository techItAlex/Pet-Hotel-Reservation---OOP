package ui;

import service.ReservationService;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridBagLayout;

public class UpdatePanel extends JPanel {
    private final ReservationService service;
    private final JTextField lookupId = new JTextField(10);
    private final JLabel errorLabel = Theme.errorLabel();
    private final JTextField firstName;
    private final JTextField lastName;
    private final JTextField contact;
    private final JTextField email;
    private final JTextField breed;
    private final JTextField age;
    private final JTextField notes;
    private final JTextField stayDays;
    private final JComboBox<String> status;
    private int currentReservationId = -1;

    public UpdatePanel(ReservationService service) {
        this.service = service;
        setLayout(new BorderLayout(0, 12));
        setBackground(Theme.CREAM);
        Theme.pad(this);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Theme.CREAM);
        header.add(Theme.heading("Update Record - Care Notes Modifier"), BorderLayout.NORTH);
        JPanel lookup = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        lookup.setBackground(Theme.CREAM);
        Theme.styleField(lookupId);
        JButton load = Theme.secondaryButton("Load");
        load.addActionListener(e -> loadRecord());
        lookup.add(Theme.label("Reservation ID"));
        lookup.add(lookupId);
        lookup.add(load);
        header.add(lookup, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Theme.CREAM);
        firstName = FormSupport.field(form, "Owner First Name", 0);
        lastName = FormSupport.field(form, "Owner Last Name", 1);
        contact = FormSupport.field(form, "Contact Number", 2);
        email = FormSupport.field(form, "Email", 3);
        breed = FormSupport.field(form, "Breed", 4);
        age = FormSupport.field(form, "Age", 5);
        notes = FormSupport.field(form, "Special Notes / Care Notes", 6);
        stayDays = FormSupport.field(form, "Stay Duration Days", 7);
        status = FormSupport.combo(form, "Status", new String[]{"Active", "Cancelled"}, 8);
        JButton save = Theme.primaryButton("Save Changes");
        save.addActionListener(e -> saveChanges());
        form.add(save, FormSupport.constraints(1, 9));
        form.add(errorLabel, FormSupport.constraints(1, 10));
        add(form, BorderLayout.CENTER);
    }

    private void loadRecord() {
        try {
            currentReservationId = Integer.parseInt(lookupId.getText().trim());
            DefaultTableModel model = service.loadEditableReservation(currentReservationId);
            if (model.getRowCount() == 0) {
                errorLabel.setText("No reservation found for that ID.");
                return;
            }
            firstName.setText(String.valueOf(model.getValueAt(0, 1)));
            lastName.setText(String.valueOf(model.getValueAt(0, 2)));
            contact.setText(String.valueOf(model.getValueAt(0, 3)));
            email.setText(nullToBlank(model.getValueAt(0, 4)));
            breed.setText(nullToBlank(model.getValueAt(0, 5)));
            age.setText(String.valueOf(model.getValueAt(0, 6)));
            notes.setText(nullToBlank(model.getValueAt(0, 7)));
            stayDays.setText(String.valueOf(model.getValueAt(0, 8)));
            status.setSelectedItem(String.valueOf(model.getValueAt(0, 9)));
            errorLabel.setText(" ");
        } catch (NumberFormatException e) {
            errorLabel.setText("Reservation ID must be numeric.");
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Load Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveChanges() {
        if (currentReservationId < 1) {
            errorLabel.setText("Load a reservation before saving.");
            return;
        }
        try {
            int parsedAge = Integer.parseInt(age.getText().trim());
            int parsedDays = Integer.parseInt(stayDays.getText().trim());
            if (firstName.getText().trim().isEmpty() || lastName.getText().trim().isEmpty() || contact.getText().trim().isEmpty()) {
                errorLabel.setText("Owner name and contact are required.");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this, "Save changes to this record?", "Confirm Update", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                service.updateReservationDetails(
                        currentReservationId,
                        firstName.getText().trim(),
                        lastName.getText().trim(),
                        contact.getText().trim(),
                        email.getText().trim(),
                        breed.getText().trim(),
                        parsedAge,
                        notes.getText().trim(),
                        parsedDays,
                        String.valueOf(status.getSelectedItem())
                );
                errorLabel.setText(" ");
                JOptionPane.showMessageDialog(this, "Record updated.");
            }
        } catch (NumberFormatException e) {
            errorLabel.setText("Age and stay duration must be numeric.");
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Update Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String nullToBlank(Object value) {
        return value == null ? "" : String.valueOf(value);
    }
}
