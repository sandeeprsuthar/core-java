package unit07;

import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P06 - Handling KEYBOARD events with KeyListener.
 *   keyPressed  - any key goes down (gives a key CODE, e.g. VK_LEFT)
 *   keyReleased - the key goes up
 *   keyTyped    - a character was typed (gives the CHARACTER, not fired for arrows/shift)
 * Arrow keys move the green box; letters are collected as typed text; Backspace deletes; Esc clears.
 *
 * @author sandeeprsuthar
 */
public class P06_KeyboardEvents extends Frame implements KeyListener {

    private int boxX = 200, boxY = 150;
    private final StringBuilder typed = new StringBuilder();
    private String lastKey = "-";

    public P06_KeyboardEvents() {
        super("P06 - Keyboard events");
        addKeyListener(this);
        setFocusable(true);
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { dispose(); }
            @Override public void windowOpened(WindowEvent e) { requestFocus(); }
        });
        setSize(460, 320);
        setLocation(40, 40);
        setBackground(Color.WHITE);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        lastKey = KeyEvent.getKeyText(code);
        switch (code) {
            case KeyEvent.VK_LEFT: boxX = Math.max(10, boxX - 20); break;
            case KeyEvent.VK_RIGHT: boxX = Math.min(getWidth() - 50, boxX + 20); break;
            case KeyEvent.VK_UP: boxY = Math.max(130, boxY - 20); break;
            case KeyEvent.VK_DOWN: boxY = Math.min(getHeight() - 50, boxY + 20); break;
            case KeyEvent.VK_BACK_SPACE: if (typed.length() > 0) typed.setLength(typed.length() - 1); break;
            case KeyEvent.VK_ESCAPE: typed.setLength(0); break;
            default:
        }
        System.out.println("keyPressed  : " + lastKey + " (code " + code + ")" + (e.isShiftDown() ? " with Shift" : ""));
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        if (Character.isLetterOrDigit(c) || c == ' ') {
            typed.append(c);
            System.out.println("keyTyped    : '" + c + "'");
        }
        repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) { }

    @Override
    public void paint(Graphics g) {
        g.setFont(new Font("SansSerif", Font.PLAIN, 14));
        g.setColor(Color.DARK_GRAY);
        g.drawString("Arrow keys move the box. Type letters. Backspace / Esc edit.", 15, 55);
        g.drawString("Last key: " + lastKey, 15, 80);
        g.setFont(new Font("Monospaced", Font.BOLD, 18));
        g.setColor(new Color(30, 64, 175));
        g.drawString("Typed: " + typed + "_", 15, 110);
        g.setColor(new Color(22, 163, 74));
        g.fillRect(boxX, boxY, 40, 40);
    }

    public static void main(String[] args) {
        new P06_KeyboardEvents().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit07.P06_KeyboardEvents
This program opens a window. Screenshot(s): screenshots/P06_KeyboardEvents.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
keyPressed  : Shift (code 16) with Shift
keyPressed  : H (code 72) with Shift
keyTyped    : 'H'
keyPressed  : I (code 73)
keyTyped    : 'i'
keyPressed  : Space (code 32)
keyTyped    : ' '
keyPressed  : Shift (code 16) with Shift
keyPressed  : J (code 74) with Shift
keyTyped    : 'J'
keyPressed  : A (code 65)
keyTyped    : 'a'
keyPressed  : V (code 86)
keyTyped    : 'v'
keyPressed  : A (code 65)
keyTyped    : 'a'
keyPressed  : Right (code 39)
keyPressed  : Right (code 39)
keyPressed  : Right (code 39)
keyPressed  : Up (code 38)
keyPressed  : Backspace (code 8)
*/
