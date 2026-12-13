package unit07;

import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P02 - The first AWT window.
 * Two ways to make a Frame: extend Frame (this class) or create one (new Frame()).
 *   setSize, setTitle, setBackground, setVisible(true)
 *   paint(Graphics g) is called by AWT whenever the window must be drawn
 *   A Frame does NOT close by itself: we must handle the window-closing event.
 *
 * @author sandeeprsuthar
 */
public class P02_FirstFrame extends Frame {

    public P02_FirstFrame() {
        super("P02 - My First Frame");
        setSize(420, 240);
        setLocation(40, 40);
        setBackground(new Color(240, 248, 255));
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) {
                System.out.println("Window closing - releasing resources");
                dispose();                      // closes this window; the program ends when no windows are left
            }
        });
    }

    @Override
    public void paint(Graphics g) {
        g.setFont(new Font("SansSerif", Font.BOLD, 22));
        g.setColor(new Color(30, 64, 175));
        g.drawString("Hello, AWT!", 40, 90);
        g.setFont(new Font("SansSerif", Font.PLAIN, 14));
        g.setColor(Color.DARK_GRAY);
        g.drawString("Frame size: " + getWidth() + " x " + getHeight(), 40, 130);
        g.drawString("Close the window with the X button.", 40, 160);
    }

    public static void main(String[] args) {
        P02_FirstFrame f = new P02_FirstFrame();
        f.setVisible(true);                     // nothing appears until setVisible(true)
        System.out.println("Frame shown: title='" + f.getTitle() + "', resizable=" + f.isResizable());
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit07.P02_FirstFrame
This program opens a window. Screenshot(s): screenshots/P02_FirstFrame.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Frame shown: title='P02 - My First Frame', resizable=true
Window closing - releasing resources
*/
