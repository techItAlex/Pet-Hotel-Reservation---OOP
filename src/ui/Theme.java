package ui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.JTableHeader;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;

public final class Theme {
    public static final Color DARK = Color.decode("#2D4A3E");
    public static final Color MID = Color.decode("#4A7C59");
    public static final Color LIGHT = Color.decode("#D6E8D0");
    public static final Color CREAM = Color.decode("#F9F5EF");
    public static final Color GOLD = Color.decode("#B08D57");
    public static final Color CHARCOAL = Color.decode("#2C2C2C");
    public static final Color ERROR = Color.decode("#C0392B");
    public static final Color WHITE = Color.WHITE;

    private Theme() {
    }

    public static JLabel heading(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Georgia", Font.BOLD, 20));
        label.setForeground(DARK);
        return label;
    }

    public static JLabel errorLabel() {
        JLabel label = new JLabel(" ");
        label.setFont(new Font("Calibri", Font.PLAIN, 10));
        label.setForeground(ERROR);
        return label;
    }

    public static JButton primaryButton(String text) {
        JButton button = new JButton(text);
        button.setUI(new BasicButtonUI());
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBackground(DARK);
        button.setForeground(WHITE);
        button.setFont(new Font("Calibri", Font.BOLD, 11));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(GOLD);
                button.setForeground(WHITE);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(DARK);
                button.setForeground(WHITE);
            }
        });
        return button;
    }

    public static JButton secondaryButton(String text) {
        JButton button = new JButton(text);
        button.setUI(new BasicButtonUI());
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBackground(CREAM);
        button.setForeground(DARK);
        button.setFont(new Font("Calibri", Font.BOLD, 11));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(MID),
                BorderFactory.createEmptyBorder(7, 12, 7, 12)
        ));
        return button;
    }

    public static void styleField(JTextField field) {
        field.setBackground(WHITE);
        field.setFont(new Font("Calibri", Font.PLAIN, 11));
        field.setForeground(CHARCOAL);
        field.setCaretColor(CHARCOAL);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(MID),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));
    }

    public static JLabel label(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Calibri", Font.PLAIN, 11));
        label.setForeground(CHARCOAL);
        return label;
    }

    public static void styleCombo(JComboBox<String> comboBox) {
        comboBox.setBackground(WHITE);
        comboBox.setForeground(CHARCOAL);
        comboBox.setFont(new Font("Calibri", Font.PLAIN, 11));
    }

    public static void pad(JComponent component) {
        component.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
    }

    public static void styleTable(JTable table) {
        table.setBackground(WHITE);
        table.setRowHeight(28);
        table.setFont(new Font("Calibri", Font.PLAIN, 10));
        table.setForeground(CHARCOAL);
        table.setGridColor(LIGHT);
        table.setDefaultRenderer(Object.class, new ZebraTableRenderer());
        JTableHeader header = table.getTableHeader();
        header.setBackground(DARK);
        header.setForeground(WHITE);
        header.setFont(new Font("Calibri", Font.BOLD, 11));
        header.setOpaque(true);
        header.setDefaultRenderer(new TableHeaderRenderer());
    }

    public static void installReadableDefaults() {
        UIManager.put("Label.foreground", CHARCOAL);
        UIManager.put("Panel.background", CREAM);
        UIManager.put("TextField.background", WHITE);
        UIManager.put("TextField.foreground", CHARCOAL);
        UIManager.put("TextField.caretForeground", CHARCOAL);
        UIManager.put("PasswordField.background", WHITE);
        UIManager.put("PasswordField.foreground", CHARCOAL);
        UIManager.put("PasswordField.caretForeground", CHARCOAL);
        UIManager.put("ComboBox.background", WHITE);
        UIManager.put("ComboBox.foreground", CHARCOAL);
        UIManager.put("Table.background", WHITE);
        UIManager.put("Table.foreground", CHARCOAL);
        UIManager.put("TabbedPane.foreground", CHARCOAL);
        UIManager.put("OptionPane.messageForeground", CHARCOAL);
    }

    public static void makeTextReadable(Component component) {
        if (component instanceof JLabel && !ERROR.equals(component.getForeground()) && !DARK.equals(component.getForeground())) {
            component.setForeground(CHARCOAL);
        }
        if (component instanceof JTextField) {
            styleField((JTextField) component);
        }
        if (component instanceof JComboBox) {
            @SuppressWarnings("unchecked")
            JComboBox<String> comboBox = (JComboBox<String>) component;
            styleCombo(comboBox);
        }
        if (component instanceof java.awt.Container) {
            for (Component child : ((java.awt.Container) component).getComponents()) {
                makeTextReadable(child);
            }
        }
    }
}
