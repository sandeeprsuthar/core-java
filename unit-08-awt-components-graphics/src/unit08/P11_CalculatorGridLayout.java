package unit08;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P11 - Lab experiment 7 (part 1): a GUI calculator using GridLayout (5 rows x 4 columns of buttons).
 * Works with the mouse and with the keyboard (digits, + - * /, Enter, Backspace, Esc).
 * The arithmetic lives in CalculatorEngine (separate class = easy to test and reuse).
 *
 * @author sandeeprsuthar
 */
public class P11_CalculatorGridLayout extends Frame {

    private final CalculatorEngine engine = new CalculatorEngine();
    private final TextField display = new TextField("0");

    public P11_CalculatorGridLayout() {
        super("P11 - Calculator (GridLayout)");
        display.setEditable(false);
        display.setFont(new Font("Monospaced", Font.BOLD, 26));
        display.setBackground(new Color(240, 253, 244));
        add(display, BorderLayout.NORTH);

        String[] keys = {"C", "<-", "%", "/",
                         "7", "8", "9", "x",
                         "4", "5", "6", "-",
                         "1", "2", "3", "+",
                         "+/-", "0", ".", "="};
        Panel pad = new Panel(new GridLayout(5, 4, 5, 5));
        for (String k : keys) {
            Button b = new Button(k);
            b.setFont(new Font("SansSerif", Font.BOLD, 18));
            if ("/x-+=".contains(k)) b.setBackground(new Color(253, 186, 116));
            if (k.equals("C")) b.setBackground(new Color(252, 165, 165));
            b.addActionListener(e -> press(k));
            b.setFocusable(false);                        // keep keyboard focus on the frame
            pad.add(b);
        }
        add(pad, BorderLayout.CENTER);

        addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                char c = e.getKeyChar();
                if (Character.isDigit(c) || c == '.' || c == '+' || c == '-' || c == '/' || c == '%') press(String.valueOf(c));
                else if (c == '*') press("x");
                else if (e.getKeyCode() == KeyEvent.VK_ENTER || c == '=') press("=");
                else if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE) press("<-");
                else if (e.getKeyCode() == KeyEvent.VK_ESCAPE) press("C");
            }
        });
        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(320, 400);
        setLocation(40, 40);
    }

    private void press(String key) {
        display.setText(engine.press(key));
        System.out.println("key " + key + " -> " + display.getText());
    }

    public static void main(String[] args) {
        P11_CalculatorGridLayout f = new P11_CalculatorGridLayout();
        f.setVisible(true);
        f.requestFocus();
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit08.P11_CalculatorGridLayout
This program opens a window. Screenshot(s): screenshots/P11_CalculatorGridLayout.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
key 7 -> 7
key 8 -> 78
key x -> 78
key 5 -> 5
key + -> 390
key 1 -> 1
key 2 -> 12
key = -> 402
*/
