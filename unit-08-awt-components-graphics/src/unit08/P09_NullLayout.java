package unit08;

import java.awt.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Label;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P09 - No layout manager (absolute positioning): setLayout(null) and setBounds(x, y, width, height).
 * Exact control, but the design does NOT adapt when the window is resized or fonts differ - prefer a
 * layout manager in real apps. Example: a fixed-size ticket-machine screen.
 *
 * @author sandeeprsuthar
 */
public class P09_NullLayout extends Frame {

    private final Label display = new Label("Select destination", Label.CENTER);
    private int fare;

    public P09_NullLayout() {
        super("P09 - Null layout (absolute positions)");
        setLayout(null);
        setBackground(new Color(241, 245, 249));

        display.setBounds(20, 45, 380, 40);
        display.setFont(new Font("Monospaced", Font.BOLD, 16));
        display.setBackground(Color.BLACK);
        display.setForeground(new Color(74, 222, 128));
        add(display);

        String[] stations = {"Anand", "Vadodara", "Ahmedabad", "Surat"};
        int[] fares = {15, 35, 45, 95};
        for (int i = 0; i < stations.length; i++) {
            Button b = new Button(stations[i]);
            b.setBounds(20 + (i % 2) * 195, 100 + (i / 2) * 50, 185, 40);      // x, y, width, height
            int f = fares[i];
            String s = stations[i];
            b.addActionListener(e -> { fare = f; display.setText("Nadiad -> " + s + "  Rs. " + f); System.out.println("Selected " + s + ", fare " + f); });
            add(b);
        }
        Button pay = new Button("PAY & PRINT TICKET");
        pay.setBounds(20, 210, 380, 40);
        pay.setBackground(new Color(30, 64, 175));
        pay.setForeground(Color.WHITE);
        pay.addActionListener(e -> {
            display.setText(fare == 0 ? "Select destination first" : "Ticket printed. Happy journey!");
            System.out.println(fare == 0 ? "Pay clicked without a destination" : "Ticket printed for Rs. " + fare);
        });
        add(pay);

        setResizable(false);                                     // the absolute design only fits this size
        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(420, 270);
        setLocation(40, 40);
    }

    public static void main(String[] args) {
        new P09_NullLayout().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit08.P09_NullLayout
This program opens a window. Screenshot(s): screenshots/P09_NullLayout.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Pay clicked without a destination
Selected Vadodara, fare 35
Ticket printed for Rs. 35
*/
