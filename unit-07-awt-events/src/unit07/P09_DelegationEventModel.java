package unit07;

import java.awt.Button;
import java.awt.Checkbox;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P09 - The Delegation Event Model.
 *   SOURCE   : a component that generates events (Button)
 *   EVENT    : an object describing what happened (ActionEvent)
 *   LISTENER : an object that is notified; it must be REGISTERED with the source (addXxxListener)
 * The source "delegates" handling to its listeners. One source can have many listeners, one listener
 * can serve many sources, and listeners can be added or removed at runtime.
 *
 * @author sandeeprsuthar
 */
public class P09_DelegationEventModel extends Frame {

    /** Listener 1: writes every action to an audit log. */
    static class AuditLogger implements ActionListener {
        public void actionPerformed(ActionEvent e) { System.out.println("  [AuditLogger] user clicked '" + e.getActionCommand() + "'"); }
    }

    /** Listener 2: counts orders. */
    class OrderCounter implements ActionListener {
        int orders;
        public void actionPerformed(ActionEvent e) { orders++; status.setText("Orders placed: " + orders); System.out.println("  [OrderCounter] orders = " + orders); }
    }

    private final Label status = new Label("Orders placed: 0          ");

    public P09_DelegationEventModel() {
        super("P09 - Delegation event model");
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 16));
        Button order = new Button("Place order");
        Button cancel = new Button("Cancel order");
        Checkbox audit = new Checkbox("Audit logging", true);

        AuditLogger logger = new AuditLogger();
        OrderCounter counter = new OrderCounter();
        order.addActionListener(logger);                 // one source -> two listeners
        order.addActionListener(counter);
        cancel.addActionListener(logger);                // one listener -> two sources

        audit.addItemListener(e -> {                     // add/remove a listener at runtime
            if (audit.getState()) { order.addActionListener(logger); cancel.addActionListener(logger); }
            else { order.removeActionListener(logger); cancel.removeActionListener(logger); }
            System.out.println("Audit logging " + (audit.getState() ? "ON (listener registered)" : "OFF (listener removed)"));
        });

        add(order); add(cancel); add(audit); add(status);
        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(440, 170);
        setLocation(40, 40);
    }

    public static void main(String[] args) {
        new P09_DelegationEventModel().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit07.P09_DelegationEventModel
This program opens a window. Screenshot(s): screenshots/P09_DelegationEventModel.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
  [AuditLogger] user clicked 'Place order'
  [OrderCounter] orders = 1
  [AuditLogger] user clicked 'Place order'
  [OrderCounter] orders = 2
  [AuditLogger] user clicked 'Cancel order'
Audit logging OFF (listener removed)
  [OrderCounter] orders = 3
*/
