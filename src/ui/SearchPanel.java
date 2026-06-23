package ui;

import service.OwnerPetService;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;

public class SearchPanel extends JPanel {
    private final OwnerPetService service;
    private final JTextField searchField = new JTextField(24);
    private final JTable table = new JTable();
    private final JLabel message = new JLabel(" ");

    public SearchPanel(OwnerPetService service) {
        this.service = service;
        setLayout(new BorderLayout(0, 12));
        setBackground(Theme.CREAM);
        Theme.pad(this);
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Theme.CREAM);
        header.add(Theme.heading("Search Record"), BorderLayout.NORTH);
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controls.setBackground(Theme.CREAM);
        Theme.styleField(searchField);
        JButton search = Theme.primaryButton("Search");
        search.addActionListener(e -> search());
        controls.add(searchField);
        controls.add(search);
        header.add(controls, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        Theme.styleTable(table);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(message, BorderLayout.SOUTH);
    }

    private void search() {
        String term = searchField.getText().trim();
        if (term.isEmpty()) {
            message.setText("Enter an owner last name, pet name, or reservation ID.");
            return;
        }
        DefaultTableModel model = service.search(term);
        table.setModel(model);
        Theme.styleTable(table);
        message.setText(model.getRowCount() == 0 ? "No matching records found for your search." : " ");
    }
}
