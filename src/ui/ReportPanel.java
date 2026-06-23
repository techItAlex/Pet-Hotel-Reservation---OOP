package ui;

import service.ReservationService;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;

public class ReportPanel extends JPanel {
    private final ReservationService service;
    private final JTable table = new JTable();
    private final JLabel message = new JLabel(" ");

    public ReportPanel(ReservationService service) {
        this.service = service;
        setLayout(new BorderLayout(0, 12));
        setBackground(Theme.CREAM);
        Theme.pad(this);
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Theme.CREAM);
        header.add(Theme.heading("Daily Care Manifest"), BorderLayout.NORTH);
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controls.setBackground(Theme.CREAM);
        JButton load = Theme.primaryButton("Generate Report");
        JButton print = Theme.secondaryButton("Print");
        load.addActionListener(e -> loadReport());
        print.addActionListener(e -> {
            try {
                table.print();
            } catch (Exception ex) {
                message.setText("Unable to print report.");
            }
        });
        controls.add(load);
        controls.add(print);
        header.add(controls, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        Theme.styleTable(table);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(message, BorderLayout.SOUTH);
    }

    private void loadReport() {
        DefaultTableModel model = service.dailyCareManifest();
        table.setModel(model);
        Theme.styleTable(table);
        message.setText(model.getRowCount() == 0 ? "No active reservations today." : " ");
    }
}
