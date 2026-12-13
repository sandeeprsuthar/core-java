package unit08;

import java.awt.Button;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Label;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P12 - Lab experiment 8 (part 1): traffic-light simulation laid out with GridBagLayout.
 * A background thread changes the light (RED 4 s -> GREEN 3 s -> YELLOW 1 s) and shows a countdown.
 * Buttons: Auto (timer), Manual RED/YELLOW/GREEN, and Pedestrian (forces RED for crossing).
 * The UI is updated through repaint() - the thread never draws directly.
 *
 * @author sandeeprsuthar
 */
public class P12_TrafficLightGridBag extends Frame {

    enum Light { RED(4, "STOP"), GREEN(3, "GO"), YELLOW(1, "GET READY");
        final int seconds; final String text;
        Light(int s, String t) { seconds = s; text = t; }
        Light next() { return this == RED ? GREEN : this == GREEN ? YELLOW : RED; }
    }

    private volatile Light light = Light.RED;
    private volatile int remaining = Light.RED.seconds;
    private volatile boolean auto = true;
    private final Label info = new Label("", Label.CENTER);

    private final Canvas signal = new Canvas() {
        @Override public void paint(Graphics g) {
            g.setColor(new Color(31, 41, 55));
            g.fillRoundRect(10, 5, 100, 290, 30, 30);
            Light[] order = {Light.RED, Light.YELLOW, Light.GREEN};
            Color[] on = {new Color(239, 68, 68), new Color(250, 204, 21), new Color(34, 197, 94)};
            for (int i = 0; i < 3; i++) {
                g.setColor(order[i] == light ? on[i] : new Color(75, 85, 99));
                g.fillOval(25, 18 + i * 92, 70, 70);
            }
        }
    };

    public P12_TrafficLightGridBag() {
        super("P12 - Traffic light (Lab 8, GridBagLayout)");
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);

        signal.setPreferredSize(new Dimension(120, 300));
        c.gridx = 0; c.gridy = 0; c.gridheight = 6;                 // the signal spans 6 rows
        add(signal, c);

        c.gridheight = 1; c.gridx = 1; c.fill = GridBagConstraints.HORIZONTAL; c.weightx = 1;
        info.setFont(new Font("SansSerif", Font.BOLD, 16));
        c.gridy = 0; add(info, c);
        String[] labels = {"Auto mode", "Manual RED", "Manual YELLOW", "Manual GREEN", "Pedestrian crossing"};
        for (int i = 0; i < labels.length; i++) {
            Button b = new Button(labels[i]);
            c.gridy = i + 1;
            add(b, c);
            final int idx = i;
            b.addActionListener(e -> handle(idx));
        }
        updateInfo();

        Thread timer = new Thread(() -> {
            while (true) {
                try { Thread.sleep(1000); } catch (InterruptedException e) { return; }
                if (!auto) continue;
                if (--remaining <= 0) { light = light.next(); remaining = light.seconds; System.out.println("Timer: light changed to " + light); }
                updateInfo();
                signal.repaint();
            }
        }, "TrafficTimer");
        timer.setDaemon(true);
        timer.start();

        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(420, 360);
        setLocation(40, 40);
    }

    private void handle(int idx) {
        switch (idx) {
            case 0: auto = true; remaining = light.seconds; break;
            case 1: auto = false; light = Light.RED; break;
            case 2: auto = false; light = Light.YELLOW; break;
            case 3: auto = false; light = Light.GREEN; break;
            default: light = Light.RED; remaining = 5; auto = true;   // hold red for 5 s so people can cross
        }
        System.out.println("Button: " + (auto ? "auto" : "manual") + ", light " + light);
        updateInfo();
        signal.repaint();
    }

    private void updateInfo() {
        info.setText(light + " - " + light.text + (auto ? "  (" + remaining + " s)" : "  (manual)"));
    }

    public static void main(String[] args) {
        new P12_TrafficLightGridBag().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit08.P12_TrafficLightGridBag
This program opens a window. Screenshot(s): screenshots/P12_TrafficLightGridBag_auto.png, screenshots/P12_TrafficLightGridBag_manual.png, screenshots/P12_TrafficLightGridBag_pedestrian.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Timer: light changed to GREEN
Timer: light changed to YELLOW
Button: manual, light GREEN
Button: auto, light RED
*/
