package unit08;

import java.awt.Button;
import java.awt.Choice;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Label;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P08 - GridBagLayout: the most flexible AWT layout. Cells can span several columns/rows and grow.
 * Each component is added with GridBagConstraints:
 *   gridx, gridy     - cell position          gridwidth, gridheight - how many cells to span
 *   weightx, weighty - who gets extra space   fill   - stretch HORIZONTAL / VERTICAL / BOTH
 *   anchor           - alignment in the cell  insets - padding around the component
 * Real world: a complaint/feedback form.
 *
 * @author sandeeprsuthar
 */
public class P08_GridBagLayoutForm extends Frame {

    private final GridBagConstraints c = new GridBagConstraints();

    public P08_GridBagLayoutForm() {
        super("P08 - GridBagLayout form");
        setLayout(new GridBagLayout());
        c.insets = new Insets(4, 6, 4, 6);

        TextField name = new TextField(), phone = new TextField(), subject = new TextField();
        Choice type = new Choice();
        for (String t : new String[]{"Hostel", "Canteen", "Library", "Transport", "Other"}) type.add(t);
        TextArea details = new TextArea("", 5, 30, TextArea.SCROLLBARS_VERTICAL_ONLY);   // wraps long lines

        put(new Label("Name"), 0, 0, 1, 0);       put(name, 1, 0, 1, 1);
        put(new Label("Phone"), 2, 0, 1, 0);      put(phone, 3, 0, 1, 1);
        put(new Label("Category"), 0, 1, 1, 0);   put(type, 1, 1, 3, 1);       // spans 3 columns
        put(new Label("Subject"), 0, 2, 1, 0);    put(subject, 1, 2, 3, 1);
        put(new Label("Details"), 0, 3, 1, 0);
        c.weighty = 1;                                                         // the text area grows vertically
        c.fill = GridBagConstraints.BOTH;
        c.gridx = 1; c.gridy = 3; c.gridwidth = 3; c.weightx = 1;
        add(details, c);
        c.weighty = 0;

        Button submit = new Button("Submit complaint");
        c.gridx = 3; c.gridy = 4; c.gridwidth = 1; c.fill = GridBagConstraints.NONE; c.anchor = GridBagConstraints.EAST; c.weightx = 0;
        add(submit, c);
        submit.addActionListener(e -> System.out.println("Complaint [" + type.getSelectedItem() + "] from " + name.getText() + ": " + subject.getText()));

        name.setText("Sandeep");
        phone.setText("9876543210");
        type.select("Library");
        subject.setText("Wi-Fi not working on 2nd floor");
        details.setText("Since Monday the Wi-Fi in the reading hall disconnects every few minutes.");

        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(520, 330);
        setLocation(40, 40);
    }

    /** Adds a component at (x, y) spanning w columns; weight decides whether it stretches horizontally. */
    private void put(java.awt.Component comp, int x, int y, int w, double weight) {
        c.gridx = x; c.gridy = y; c.gridwidth = w; c.weightx = weight;
        c.fill = weight > 0 ? GridBagConstraints.HORIZONTAL : GridBagConstraints.NONE;
        c.anchor = GridBagConstraints.WEST;
        add(comp, c);
    }

    public static void main(String[] args) {
        new P08_GridBagLayoutForm().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit08.P08_GridBagLayoutForm
This program opens a window. Screenshot(s): screenshots/P08_GridBagLayoutForm.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Complaint [Library] from Sandeep: Wi-Fi not working on 2nd floor
*/
