package main;

import ui.LoginFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class PawStayApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            ui.Theme.installReadableDefaults();
            new LoginFrame().setVisible(true);
        });
    }
}
