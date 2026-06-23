package ui;

import service.OwnerPetService;
import service.ReservationService;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.GridLayout;

public class MainFrame extends JFrame {
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel content = new JPanel(cardLayout);

    public MainFrame() {
        OwnerPetService ownerPetService = new OwnerPetService();
        ReservationService reservationService = new ReservationService();

        setTitle("PawStay - Pet Hotel Reservation System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.add(sidebar(), BorderLayout.WEST);

        content.add(new WelcomePanel(), "home");
        content.add(new AddRecordPanel(ownerPetService), "add");
        content.add(new ViewRecordsPanel(ownerPetService, reservationService), "view");
        content.add(new SearchPanel(ownerPetService), "search");
        content.add(new UpdatePanel(reservationService), "update");
        content.add(new CancelReservationPanel(reservationService), "cancel");
        content.add(new ReportPanel(reservationService), "report");
        root.add(content, BorderLayout.CENTER);

        setContentPane(root);
        pack();
    }

    private JPanel sidebar() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Theme.DARK);
        panel.setPreferredSize(new Dimension(205, 600));

        JLabel title = new JLabel("  PawStay");
        title.setForeground(Theme.WHITE);
        title.setFont(new java.awt.Font("Georgia", java.awt.Font.BOLD, 22));
        panel.add(title, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(8, 1, 0, 4));
        buttons.setBackground(Theme.DARK);
        addNav(buttons, "Main Menu", "home");
        addNav(buttons, "Owner & Pet Registration", "add");
        addNav(buttons, "View All Records", "view");
        addNav(buttons, "Search Record", "search");
        addNav(buttons, "Update Care Notes", "update");
        addNav(buttons, "Cancel Reservation", "cancel");
        addNav(buttons, "Daily Care Manifest", "report");

        JButton logout = navButton("Logout");
        logout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Log out of PawStay?", "Confirm Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame().setVisible(true);
            }
        });
        buttons.add(logout);
        panel.add(buttons, BorderLayout.CENTER);
        return panel;
    }

    private void addNav(JPanel parent, String text, String card) {
        JButton button = navButton(text);
        button.addActionListener(e -> cardLayout.show(content, card));
        parent.add(button);
    }

    private JButton navButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(Theme.DARK);
        button.setForeground(Theme.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(Theme.MID);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(Theme.DARK);
            }
        });
        return button;
    }
}

