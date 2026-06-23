package ui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

public class WelcomePanel extends JPanel {
    public WelcomePanel() {
        setLayout(new BorderLayout(0, 18));
        setBackground(Theme.CREAM);
        Theme.pad(this);
        add(hero(), BorderLayout.NORTH);
        add(contentGrid(), BorderLayout.CENTER);
    }

    private JComponent hero() {
        JPanel panel = new JPanel(new BorderLayout(16, 8));
        panel.setBackground(Theme.DARK);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 4, 0, Theme.GOLD),
                BorderFactory.createEmptyBorder(22, 24, 22, 24)
        ));

        JLabel title = new JLabel("Welcome to PawStay");
        title.setForeground(Theme.WHITE);
        title.setFont(new Font("Georgia", Font.BOLD, 28));

        JLabel subtitle = new JLabel("<html><body style='width:620px'>A calm staff dashboard for owner records, pet stays, care notes, and today's active reservations.</body></html>");
        subtitle.setForeground(Theme.LIGHT);
        subtitle.setFont(new Font("Calibri", Font.PLAIN, 14));

        JPanel copy = new JPanel(new BorderLayout(0, 8));
        copy.setOpaque(false);
        copy.add(title, BorderLayout.NORTH);
        copy.add(subtitle, BorderLayout.CENTER);

        JLabel badge = new JLabel("Pet Hotel Desk", JLabel.CENTER);
        badge.setOpaque(true);
        badge.setBackground(Theme.GOLD);
        badge.setForeground(Theme.WHITE);
        badge.setFont(new Font("Calibri", Font.BOLD, 13));
        badge.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));

        panel.add(copy, BorderLayout.CENTER);
        panel.add(badge, BorderLayout.EAST);
        return panel;
    }

    private JComponent contentGrid() {
        JPanel wrapper = new JPanel(new BorderLayout(0, 16));
        wrapper.setBackground(Theme.CREAM);

        JPanel cards = new JPanel(new GridLayout(2, 3, 14, 14));
        cards.setBackground(Theme.CREAM);
        cards.add(actionCard("New Stay", "Register an owner, pet, and room reservation in one flow.", "01"));
        cards.add(actionCard("Records", "Review owner, pet, and reservation tables with fresh database data.", "02"));
        cards.add(actionCard("Search", "Find reservations by owner last name, pet name, or reservation ID.", "03"));
        cards.add(actionCard("Care Notes", "Update owner details, pet care notes, stay duration, and status.", "04"));
        cards.add(actionCard("Cancel", "Soft-cancel reservations while preserving owner and pet history.", "05"));
        cards.add(actionCard("Manifest", "Generate today's active care list for staff handoff.", "06"));

        JPanel bottom = new JPanel(new GridLayout(1, 2, 14, 0));
        bottom.setBackground(Theme.CREAM);
        bottom.add(infoPanel("Today's Workflow", new String[]{
                "Check active reservations",
                "Confirm room assignments",
                "Review special care notes",
                "Update cancelled or extended stays"
        }));
        bottom.add(infoPanel("Default Demo Login", new String[]{
                "Username: admin",
                "Password: admin123",
                "Database: pawstay_db",
                "Connector/J required in lib"
        }));

        wrapper.add(cards, BorderLayout.CENTER);
        wrapper.add(bottom, BorderLayout.SOUTH);
        return wrapper;
    }

    private JComponent actionCard(String title, String body, String number) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(Theme.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.LIGHT),
                BorderFactory.createEmptyBorder(14, 14, 14, 14)
        ));
        card.setPreferredSize(new Dimension(170, 118));

        JLabel index = new JLabel(number);
        index.setForeground(Theme.GOLD);
        index.setFont(new Font("Georgia", Font.BOLD, 18));

        JLabel heading = new JLabel(title);
        heading.setForeground(Theme.DARK);
        heading.setFont(new Font("Georgia", Font.BOLD, 16));

        JLabel text = new JLabel("<html><body style='width:150px'>" + body + "</body></html>");
        text.setForeground(Theme.CHARCOAL);
        text.setFont(new Font("Calibri", Font.PLAIN, 12));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(heading, BorderLayout.WEST);
        top.add(index, BorderLayout.EAST);
        card.add(top, BorderLayout.NORTH);
        card.add(text, BorderLayout.CENTER);
        return card;
    }

    private JComponent infoPanel(String title, String[] lines) {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(new Color(214, 232, 208));
        panel.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        JLabel heading = new JLabel(title);
        heading.setForeground(Theme.DARK);
        heading.setFont(new Font("Georgia", Font.BOLD, 16));

        JPanel list = new JPanel(new GridLayout(lines.length, 1, 0, 4));
        list.setOpaque(false);
        for (String line : lines) {
            JLabel label = new JLabel(line);
            label.setForeground(Theme.CHARCOAL);
            label.setFont(new Font("Calibri", Font.PLAIN, 12));
            list.add(label);
        }

        panel.add(heading, BorderLayout.NORTH);
        panel.add(list, BorderLayout.CENTER);
        return panel;
    }
}