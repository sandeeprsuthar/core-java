package unit07;

import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P04 - Handling ACTION events (button clicks, pressing Enter in a text field).
 * The frame itself is the listener: it implements ActionListener and registers with addActionListener.
 * One actionPerformed() handles several sources using getSource() / getActionCommand().
 *
 * @author sandeeprsuthar
 */
public class P04_ActionEvents extends Frame implements ActionListener {

    private final Label countLabel = new Label("Visitors: 0", Label.CENTER);
    private final TextField nameField = new TextField(15);
    private final Label greeting = new Label("Type a name and press Enter", Label.CENTER);
    private final Button plus = new Button("+1"), reset = new Button("Reset");
    private int visitors;

    public P04_ActionEvents() {
        super("P04 - Action events");
        setLayout(new FlowLayout(FlowLayout.CENTER, 12, 14));
        countLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        countLabel.setPreferredSize(new java.awt.Dimension(380, 30));
        greeting.setPreferredSize(new java.awt.Dimension(380, 24));
        add(countLabel);
        add(plus);
        add(reset);
        add(new Label("Name:"));
        add(nameField);
        add(greeting);

        plus.addActionListener(this);                       // register the listener with each source
        reset.addActionListener(this);
        nameField.addActionListener(this);                  // Enter key in a TextField fires an ActionEvent

        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { dispose(); }
        });
        setSize(420, 220);
        setLocation(40, 40);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("ActionEvent from " + e.getSource().getClass().getSimpleName() + ", command='" + e.getActionCommand() + "'");
        if (e.getSource() == plus) visitors++;
        else if (e.getSource() == reset) visitors = 0;
        else if (e.getSource() == nameField) greeting.setText("Welcome, " + nameField.getText() + "!");
        countLabel.setText("Visitors: " + visitors);
    }

    public static void main(String[] args) {
        new P04_ActionEvents().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit07.P04_ActionEvents
This program opens a window. Screenshot(s): screenshots/P04_ActionEvents.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
ActionEvent from Button, command='+1'
ActionEvent from Button, command='+1'
ActionEvent from Button, command='+1'
ActionEvent from TextField, command='Sandeep'
*/
