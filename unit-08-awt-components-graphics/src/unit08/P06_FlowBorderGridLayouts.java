package unit08;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P06 - Layout managers decide the size and position of components.
 *   FlowLayout   : left-to-right in rows, like words (default for Panel)
 *   BorderLayout : NORTH, SOUTH, EAST, WEST, CENTER (default for Frame)
 *   GridLayout   : equal-size cells in rows and columns
 * The frame uses BorderLayout; each region holds a panel with a different layout. Resize the window to
 * see how each manager reacts.
 *
 * @author sandeeprsuthar
 */
public class P06_FlowBorderGridLayouts extends Frame {

    public P06_FlowBorderGridLayouts() {
        super("P06 - Flow, Border and Grid layouts");
        setLayout(new BorderLayout(6, 6));                         // gaps between regions

        Panel north = new Panel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        north.setBackground(new Color(219, 234, 254));
        north.add(new Label("FlowLayout (NORTH):"));
        for (String s : new String[]{"Home", "Courses", "Results", "Library", "Contact"}) north.add(new Button(s));

        Panel center = new Panel(new GridLayout(3, 3, 4, 4));      // a 3x3 keypad
        center.setBackground(new Color(220, 252, 231));
        for (int i = 1; i <= 9; i++) center.add(new Button("Grid " + i));

        Panel west = new Panel(new GridLayout(4, 1, 4, 4));        // a vertical menu
        west.setBackground(new Color(254, 243, 199));
        for (String s : new String[]{"WEST", "Profile", "Fees", "Logout"}) west.add(new Button(s));

        add(north, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(west, BorderLayout.WEST);
        add(new Button("EAST"), BorderLayout.EAST);
        add(new Label("SOUTH: status bar - BorderLayout stretches each region to fill the window", Label.CENTER), BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(620, 330);
        setLocation(40, 40);
    }

    public static void main(String[] args) {
        P06_FlowBorderGridLayouts f = new P06_FlowBorderGridLayouts();
        f.setVisible(true);
        System.out.println("Frame layout: " + f.getLayout().getClass().getSimpleName());
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit08.P06_FlowBorderGridLayouts
This program opens a window. Screenshot(s): screenshots/P06_FlowBorderGridLayouts.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Frame layout: BorderLayout
*/
