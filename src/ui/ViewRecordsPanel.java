package ui;

import service.OwnerPetService;
import service.ReservationService;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTabbedPane;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;

public class ViewRecordsPanel extends JPanel {
    public ViewRecordsPanel(OwnerPetService ownerPetService, ReservationService reservationService) {
        setLayout(new BorderLayout(0, 12));
        setBackground(Theme.CREAM);
        Theme.pad(this);
        add(Theme.heading("View All Records"), BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("All Owners", tablePanel(() -> ownerPetService.ownersTableModel()));
        tabs.add("All Pets", tablePanel(() -> ownerPetService.petsTableModel()));
        tabs.add("All Reservations", tablePanel(() -> reservationService.reservationsTableModel()));
        add(tabs, BorderLayout.CENTER);
    }

    private JPanel tablePanel(ModelLoader loader) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Theme.CREAM);
        JTable table = new JTable();
        Theme.styleTable(table);
        JLabel emptyLabel = new JLabel(" ");
        javax.swing.JButton refresh = Theme.secondaryButton("Refresh");
        refresh.addActionListener(e -> load(table, emptyLabel, loader));
        panel.add(refresh, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(emptyLabel, BorderLayout.SOUTH);
        load(table, emptyLabel, loader);
        return panel;
    }

    private void load(JTable table, JLabel emptyLabel, ModelLoader loader) {
        DefaultTableModel model = loader.load();
        table.setModel(model);
        Theme.styleTable(table);
        emptyLabel.setText(model.getRowCount() == 0 ? "No records found." : " ");
    }

    private interface ModelLoader {
        DefaultTableModel load();
    }
}

