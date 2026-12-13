package unit07;

import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * P05 - Lab experiment 6: a program that creates a Frame and implements MouseListener.
 * The Frame implements all five MouseListener methods (and MouseMotionListener for movement):
 *   mouseClicked, mousePressed, mouseReleased, mouseEntered, mouseExited  (+ mouseMoved, mouseDragged)
 * Every click draws a dot (left = blue, right = red); the status line shows the latest event.
 *
 * @author sandeeprsuthar
 */
public class P05_MouseListenerFrame extends Frame implements MouseListener, MouseMotionListener {

    private final List<Point> dots = new ArrayList<>();
    private final List<Color> colors = new ArrayList<>();
    private String status = "Move or click the mouse inside the window";
    private int x = -1, y = -1;

    public P05_MouseListenerFrame() {
        super("P05 - MouseListener (Lab 6)");
        addMouseListener(this);                 // the frame listens to its own mouse events
        addMouseMotionListener(this);
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { dispose(); }
        });
        setSize(500, 340);
        setLocation(40, 40);
        setBackground(Color.WHITE);
    }

    @Override public void mouseClicked(MouseEvent e) {
        dots.add(e.getPoint());
        colors.add(e.getButton() == MouseEvent.BUTTON3 ? Color.RED : Color.BLUE);
        show("mouseClicked at (" + e.getX() + ", " + e.getY() + ") button " + e.getButton() + ", clicks " + e.getClickCount());
    }
    @Override public void mousePressed(MouseEvent e) { show("mousePressed at (" + e.getX() + ", " + e.getY() + ")"); }
    @Override public void mouseReleased(MouseEvent e) { show("mouseReleased at (" + e.getX() + ", " + e.getY() + ")"); }
    @Override public void mouseEntered(MouseEvent e) { show("mouseEntered the window"); }
    @Override public void mouseExited(MouseEvent e) { show("mouseExited the window"); }
    @Override public void mouseMoved(MouseEvent e) { x = e.getX(); y = e.getY(); repaint(); }    // too frequent to log
    @Override public void mouseDragged(MouseEvent e) { x = e.getX(); y = e.getY(); status = "mouseDragged to (" + x + ", " + y + ")"; repaint(); }

    private void show(String msg) {
        status = msg;
        System.out.println(msg);
        repaint();
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(new Color(30, 64, 175));
        g.setFont(new Font("SansSerif", Font.BOLD, 14));
        g.drawString("Left click = blue dot, right click = red dot", 20, 60);
        g.setFont(new Font("SansSerif", Font.PLAIN, 13));
        g.setColor(Color.DARK_GRAY);
        g.drawString("Last event: " + status, 20, 85);
        g.drawString("Pointer: " + (x < 0 ? "-" : "(" + x + ", " + y + ")") + "   Dots: " + dots.size(), 20, 105);
        for (int i = 0; i < dots.size(); i++) {
            g.setColor(colors.get(i));
            g.fillOval(dots.get(i).x - 8, dots.get(i).y - 8, 16, 16);
        }
    }

    public static void main(String[] args) {
        new P05_MouseListenerFrame().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit07.P05_MouseListenerFrame
This program opens a window. Screenshot(s): screenshots/P05_MouseListenerFrame.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
mouseEntered the window
mousePressed at (100, 200)
mouseReleased at (100, 200)
mouseClicked at (100, 200) button 1, clicks 1
mousePressed at (250, 250)
mouseReleased at (250, 250)
mouseClicked at (250, 250) button 1, clicks 1
mousePressed at (380, 180)
mouseReleased at (380, 180)
mouseClicked at (380, 180) button 3, clicks 1
mousePressed at (160, 280)
mouseReleased at (160, 280)
mouseClicked at (160, 280) button 1, clicks 1
*/
