package ui;

import service.AuthService;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.GridBagLayout;

public class LoginFrame extends JFrame {
    private final JTextField usernameField = new JTextField(20);
    private final JPasswordField passwordField = new JPasswordField(20);
    private final JLabel errorLabel = Theme.errorLabel();
    private final AuthService authService = new AuthService();

    public LoginFrame() {
        setTitle("PawStay - Staff Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(400, 500));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(0, 16));
        root.setBackground(Theme.CREAM);
        Theme.pad(root);
        root.add(Theme.heading("PawStay Staff Login"), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Theme.CREAM);
        Theme.styleField(usernameField);
        Theme.styleField(passwordField);
        form.add(Theme.label("Username"), FormSupport.constraints(0, 0));
        form.add(usernameField, FormSupport.constraints(1, 0));
        form.add(Theme.label("Password"), FormSupport.constraints(0, 1));
        form.add(passwordField, FormSupport.constraints(1, 1));
        form.add(errorLabel, FormSupport.constraints(1, 2));

        javax.swing.JButton signIn = Theme.primaryButton("Sign In");
        signIn.addActionListener(e -> signIn());
        form.add(signIn, FormSupport.constraints(1, 3));
        root.add(form, BorderLayout.CENTER);
        Theme.makeTextReadable(root);
        setContentPane(root);
        pack();
    }

    private void signIn() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Username and password are required.");
            return;
        }

        try {
            if (authService.authenticate(username, password)) {
                dispose();
                SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
            } else {
                errorLabel.setText("Invalid username or password. Please try again.");
            }
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
