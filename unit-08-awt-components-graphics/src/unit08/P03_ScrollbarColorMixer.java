package unit08;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.Scrollbar;
import java.awt.event.AdjustmentEvent;
import java.awt.event.AdjustmentListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P03 - Scrollbar and AdjustmentListener: an RGB colour mixer with a Canvas preview.
 *   new Scrollbar(orientation, value, visibleAmount, minimum, maximum)
 * Dragging any bar fires adjustmentValueChanged; the Canvas repaints in the new colour and shows the
 * hex code used in web design.
 *
 * @author sandeeprsuthar
 */
public class P03_ScrollbarColorMixer extends Frame implements AdjustmentListener {

    private final Scrollbar red = bar(), green = bar(), blue = bar();
    private final Label values = new Label("", Label.CENTER);
    private final Canvas preview = new Canvas() {
        @Override public void paint(Graphics g) {
            Color c = new Color(red.getValue(), green.getValue(), blue.getValue());
            g.setColor(c);
            g.fillRect(0, 0, getWidth(), getHeight());
            g.setColor(c.getRed() + c.getGreen() + c.getBlue() > 380 ? Color.BLACK : Color.WHITE);
            g.setFont(new Font("Monospaced", Font.BOLD, 22));
            g.drawString(String.format("#%02X%02X%02X", c.getRed(), c.getGreen(), c.getBlue()), 20, 40);
        }
    };

    public P03_ScrollbarColorMixer() {
        super("P03 - Scrollbar colour mixer");
        Panel bars = new Panel(new GridLayout(3, 2, 6, 6));
        bars.add(new Label("Red")); bars.add(red);
        bars.add(new Label("Green")); bars.add(green);
        bars.add(new Label("Blue")); bars.add(blue);
        red.setValue(30); green.setValue(64); blue.setValue(175);
        for (Scrollbar s : new Scrollbar[]{red, green, blue}) s.addAdjustmentListener(this);

        add(preview, BorderLayout.CENTER);
        add(bars, BorderLayout.SOUTH);
        add(values, BorderLayout.NORTH);
        update();
        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(420, 300);
        setLocation(40, 40);
    }

    private static Scrollbar bar() {
        return new Scrollbar(Scrollbar.HORIZONTAL, 0, 10, 0, 265);   // max - visible = 255
    }

    @Override
    public void adjustmentValueChanged(AdjustmentEvent e) {
        update();
        System.out.println("Adjusted -> " + values.getText());
    }

    private void update() {
        values.setText("R=" + red.getValue() + "  G=" + green.getValue() + "  B=" + blue.getValue());
        preview.repaint();
    }

    public static void main(String[] args) {
        new P03_ScrollbarColorMixer().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit08.P03_ScrollbarColorMixer
This program opens a window. Screenshot(s): screenshots/P03_ScrollbarColorMixer.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Adjusted -> R=47  G=64  B=175
Adjusted -> R=65  G=64  B=175
Adjusted -> R=102  G=64  B=175
Adjusted -> R=102  G=64  B=175
Adjusted -> R=121  G=64  B=175
Adjusted -> R=156  G=64  B=175
Adjusted -> R=175  G=64  B=175
Adjusted -> R=193  G=64  B=175
Adjusted -> R=212  G=64  B=175
Adjusted -> R=212  G=64  B=175
Adjusted -> R=212  G=64  B=159
Adjusted -> R=212  G=64  B=143
Adjusted -> R=212  G=64  B=129
Adjusted -> R=212  G=64  B=98
Adjusted -> R=212  G=64  B=98
Adjusted -> R=212  G=64  B=83
Adjusted -> R=212  G=64  B=68
Adjusted -> R=212  G=64  B=52
Adjusted -> R=212  G=64  B=38
Adjusted -> R=212  G=64  B=22
Adjusted -> R=212  G=64  B=22
*/
