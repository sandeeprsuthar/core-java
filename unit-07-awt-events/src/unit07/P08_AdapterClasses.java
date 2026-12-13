package unit07;

import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P08 - Adapter classes.
 * A listener INTERFACE forces you to write every method (WindowListener has 7). An ADAPTER class
 * implements them all as empty methods, so you extend it and override only what you need.
 *
 *   WindowAdapter, MouseAdapter, MouseMotionAdapter, KeyAdapter, FocusAdapter, ComponentAdapter...
 *   (ActionListener has only one method, so it has no adapter - use a lambda instead.)
 *
 * Shown here as: a named inner class, anonymous inner classes, and a lambda.
 *
 * @author sandeeprsuthar
 */
public class P08_AdapterClasses extends Frame {

    private int clicks, doubleClicks;
    private String lastKey = "-";

    /** 1) Named inner class extending an adapter - can be reused. */
    class CloseHandler extends WindowAdapter {
        @Override public void windowClosing(WindowEvent e) {
            System.out.println("WindowAdapter.windowClosing -> bye (clicks=" + clicks + ", double clicks=" + doubleClicks + ")");
            dispose();
        }
    }

    public P08_AdapterClasses() {
        super("P08 - Adapter classes");
        addWindowListener(new CloseHandler());

        addMouseListener(new MouseAdapter() {                 // 2) anonymous inner class: only one method written
            @Override public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) doubleClicks++; else clicks++;
                System.out.println("MouseAdapter.mouseClicked: clickCount=" + e.getClickCount());
                repaint();
            }
        });

        addKeyListener(new KeyAdapter() {
            @Override public void keyReleased(KeyEvent e) {
                lastKey = KeyEvent.getKeyText(e.getKeyCode());
                System.out.println("KeyAdapter.keyReleased: " + lastKey);
                repaint();
            }
        });

        Runnable greet = () -> System.out.println("lambda: window ready");   // 3) lambda for single-method interfaces
        greet.run();

        setSize(420, 220);
        setLocation(40, 40);
        setBackground(new Color(255, 251, 235));
    }

    @Override
    public void paint(Graphics g) {
        g.setFont(new Font("SansSerif", Font.PLAIN, 15));
        g.drawString("Single clicks: " + clicks + "    Double clicks: " + doubleClicks, 25, 80);
        g.drawString("Last key released: " + lastKey, 25, 110);
        g.setColor(Color.GRAY);
        g.drawString("Only 3 handler methods written;", 25, 150);
        g.drawString("the adapters supply the empty rest.", 25, 172);
    }

    public static void main(String[] args) {
        P08_AdapterClasses f = new P08_AdapterClasses();
        f.setVisible(true);
        f.requestFocus();
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit07.P08_AdapterClasses
This program opens a window. Screenshot(s): screenshots/P08_AdapterClasses.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
lambda: window ready
MouseAdapter.mouseClicked: clickCount=1
MouseAdapter.mouseClicked: clickCount=1
MouseAdapter.mouseClicked: clickCount=1
MouseAdapter.mouseClicked: clickCount=2
KeyAdapter.keyReleased: A
WindowAdapter.windowClosing -> bye (clicks=3, double clicks=1)
*/
