package unit08;

import java.awt.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P13 - Lab experiment 8 (part 2): a calculator laid out with GridBagLayout.
 * Unlike GridLayout, cells can be different sizes: the display spans 4 columns, "0" spans 2 columns
 * and "=" spans 2 rows - like a real desk calculator. It also keeps a small history line.
 *
 * @author sandeeprsuthar
 */
public class P13_CalculatorGridBag extends Frame {

    private final CalculatorEngine engine = new CalculatorEngine();
    private final TextField display = new TextField("0");
    private final Label history = new Label(" ");
    private final StringBuilder expr = new StringBuilder();
    private final GridBagConstraints c = new GridBagConstraints();

    public P13_CalculatorGridBag() {
        super("P13 - Calculator (GridBagLayout)");
        setLayout(new GridBagLayout());
        c.insets = new Insets(3, 3, 3, 3);
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1; c.weighty = 1;

        history.setForeground(Color.GRAY);
        place(history, 0, 0, 4, 1);
        display.setEditable(false);
        display.setFont(new Font("Monospaced", Font.BOLD, 26));
        place(display, 0, 1, 4, 1);                                   // spans 4 columns

        Object[][] layout = {                                         // key, x, y, width, height
            {"C", 0, 2, 1, 1}, {"/", 1, 2, 1, 1}, {"x", 2, 2, 1, 1}, {"-", 3, 2, 1, 1},
            {"7", 0, 3, 1, 1}, {"8", 1, 3, 1, 1}, {"9", 2, 3, 1, 1}, {"+", 3, 3, 1, 2},   // + is 2 rows tall
            {"4", 0, 4, 1, 1}, {"5", 1, 4, 1, 1}, {"6", 2, 4, 1, 1},
            {"1", 0, 5, 1, 1}, {"2", 1, 5, 1, 1}, {"3", 2, 5, 1, 1}, {"=", 3, 5, 1, 2},   // = is 2 rows tall
            {"0", 0, 6, 2, 1}, {".", 2, 6, 1, 1}                                           // 0 is 2 columns wide
        };
        for (Object[] k : layout) {
            String key = (String) k[0];
            Button b = new Button(key);
            b.setFont(new Font("SansSerif", Font.BOLD, 18));
            if ("+-x/=".contains(key)) b.setBackground(new Color(191, 219, 254));
            b.addActionListener(e -> press(key));
            place(b, (Integer) k[1], (Integer) k[2], (Integer) k[3], (Integer) k[4]);
        }
        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(300, 400);
        setLocation(40, 40);
    }

    private void place(java.awt.Component comp, int x, int y, int w, int h) {
        c.gridx = x; c.gridy = y; c.gridwidth = w; c.gridheight = h;
        add(comp, c);
    }

    /** Shows the whole calculation, e.g. "12 + 30 x 2 = 84" (evaluated left to right like a basic calculator). */
    private void press(String key) {
        String before = display.getText();
        String now = engine.press(key);
        if (key.equals("C")) {
            expr.setLength(0);
        } else if ("+-x/".contains(key)) {
            expr.append(before).append(' ').append(key).append(' ');
        } else if (key.equals("=") && expr.length() > 0) {
            history.setText(expr + before + " = " + now);
            System.out.println(history.getText());
            expr.setLength(0);
        }
        display.setText(now);
    }

    public static void main(String[] args) {
        new P13_CalculatorGridBag().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit08.P13_CalculatorGridBag
This program opens a window. Screenshot(s): screenshots/P13_CalculatorGridBag.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
12 + 30 x 2 = 84
*/
