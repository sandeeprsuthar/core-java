package unit16;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 * P03 - Real world: a student records screen with JTable.
 *   DefaultTableModel holds the data (rows/columns); JTable shows it; TableRowSorter sorts by clicking a
 *   column header and filters rows as you type in the search box.
 *   Buttons add a row and delete the selected row; the footer shows count and average CGPA.
 *
 * @author sandeeprsuthar
 */
public class P03_JTableStudentManager extends JFrame {

    private final DefaultTableModel model = new DefaultTableModel(new String[]{"Enrollment", "Name", "Branch", "CGPA"}, 0) {
        @Override public Class<?> getColumnClass(int col) { return col == 3 ? Double.class : String.class; }   // sort CGPA as numbers
        @Override public boolean isCellEditable(int r, int col) { return col != 0; }                            // id is read-only
    };
    private final JTable table = new JTable(model);
    private final TableRowSorter<DefaultTableModel> sorter;
    private final JLabel footer = new JLabel();
    private int next = 7;

    public P03_JTableStudentManager() {
        super("P03 - Student records (JTable)");
        Object[][] data = {{"22IT001", "Sandeep Suthar", "IT", 8.75}, {"22IT002", "Priya Shah", "IT", 9.10}, {"22CE003", "Rahul Patel", "CE", 6.40},
                {"22IT004", "Kavya Joshi", "IT", 8.05}, {"22EC005", "Mehul Desai", "EC", 7.20}, {"22CE006", "Ananya Rao", "CE", 9.45}};
        for (Object[] r : data) model.addRow(r);
        sorter = new TableRowSorter<>(model);            // create the sorter AFTER loading rows, then attach it
        table.setRowSorter(sorter);
        table.setRowHeight(22);

        JTextField search = new JTextField(14);
        search.getDocument().addDocumentListener(new DocumentListener() {
            // apply the filter after the text change has finished (invokeLater keeps Swing's event order safe)
            public void insertUpdate(DocumentEvent e) { SwingUtilities.invokeLater(() -> filter(search.getText())); }
            public void removeUpdate(DocumentEvent e) { SwingUtilities.invokeLater(() -> filter(search.getText())); }
            public void changedUpdate(DocumentEvent e) { SwingUtilities.invokeLater(() -> filter(search.getText())); }
        });
        JButton add = new JButton("Add"), delete = new JButton("Delete selected");
        add.addActionListener(e -> {
            model.addRow(new Object[]{String.format("22IT%03d", next++), "New Student", "IT", 7.0});
            System.out.println("Row added, total " + model.getRowCount());
            updateFooter();
        });
        delete.addActionListener(e -> {
            int viewRow = table.getSelectedRow();
            if (viewRow < 0) { System.out.println("Delete: nothing selected"); return; }
            int modelRow = table.convertRowIndexToModel(viewRow);         // view and model rows differ after sorting
            System.out.println("Deleted " + model.getValueAt(modelRow, 1));
            model.removeRow(modelRow);
            updateFooter();
        });

        JPanel top = new JPanel();
        top.add(new JLabel("Search:"));
        top.add(search);
        top.add(add);
        top.add(delete);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
        updateFooter();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 330);
        setLocation(40, 40);
    }

    private void filter(String text) {
        sorter.setRowFilter(text.trim().isEmpty() ? null : RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(text.trim())));
        System.out.println("Filter '" + text + "' -> " + sorter.getViewRowCount() + " row(s) visible");
        updateFooter();
    }

    private void updateFooter() {
        double sum = 0;
        for (int i = 0; i < model.getRowCount(); i++) sum += (Double) model.getValueAt(i, 3);
        footer.setText(String.format("  %d students, average CGPA %.2f, showing %d", model.getRowCount(), model.getRowCount() == 0 ? 0 : sum / model.getRowCount(), sorter.getViewRowCount()));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new P03_JTableStudentManager().setVisible(true));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit16.P03_JTableStudentManager
This program opens a window. Screenshot(s): screenshots/P03_JTableStudentManager_filtered.png, screenshots/P03_JTableStudentManager_sorted.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Filter 'I' -> 4 row(s) visible
Filter 'IT' -> 3 row(s) visible
*/
