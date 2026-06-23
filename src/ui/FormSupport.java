package ui;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridBagConstraints;
import java.awt.Insets;

public final class FormSupport {
    private FormSupport() {
    }

    public static GridBagConstraints constraints(int x, int y) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = x == 1 ? 1.0 : 0.0;
        return gbc;
    }

    public static JTextField field(JPanel panel, String label, int row) {
        panel.add(Theme.label(label), constraints(0, row));
        JTextField field = new JTextField(20);
        Theme.styleField(field);
        panel.add(field, constraints(1, row));
        return field;
    }

    public static JComboBox<String> combo(JPanel panel, String label, String[] values, int row) {
        panel.add(Theme.label(label), constraints(0, row));
        JComboBox<String> comboBox = new JComboBox<>(values);
        Theme.styleCombo(comboBox);
        panel.add(comboBox, constraints(1, row));
        return comboBox;
    }
}
