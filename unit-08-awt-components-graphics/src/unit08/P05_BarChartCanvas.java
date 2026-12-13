package unit08;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Panel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P05 - Real world: a bar chart of monthly sales drawn with Graphics, plus a pie-chart view.
 * Shows scaling data to pixels, axes and grid lines, FontMetrics for centring text, and switching
 * views with buttons.
 *
 * @author sandeeprsuthar
 */
public class P05_BarChartCanvas extends Frame {

    static final String[] MONTHS = {"Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
    static final int[] SALES = {42, 58, 35, 71, 66, 90};                // in thousand rupees
    static final Color[] PALETTE = {new Color(37, 99, 235), new Color(22, 163, 74), new Color(234, 179, 8),
            new Color(220, 38, 38), new Color(147, 51, 234), new Color(13, 148, 136)};

    private boolean pie;

    private final Canvas chart = new Canvas() {
        @Override public void paint(Graphics g) {
            if (pie) drawPie(g); else drawBars(g);
        }
    };

    public P05_BarChartCanvas() {
        super("P05 - Sales chart");
        Panel buttons = new Panel();
        Button bars = new Button("Bar chart"), pieBtn = new Button("Pie chart");
        bars.addActionListener(e -> { pie = false; chart.repaint(); System.out.println("Showing bar chart"); });
        pieBtn.addActionListener(e -> { pie = true; chart.repaint(); System.out.println("Showing pie chart"); });
        buttons.add(bars);
        buttons.add(pieBtn);
        chart.setBackground(Color.WHITE);
        add(chart, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(520, 400);
        setLocation(40, 40);
    }

    private void drawBars(Graphics g) {
        int left = 60, bottom = chart.getHeight() - 40, top = 40, max = 100;
        int barW = (chart.getWidth() - left - 30) / SALES.length;
        g.setFont(new Font("SansSerif", Font.BOLD, 15));
        g.setColor(Color.BLACK);
        g.drawString("Monthly sales (Rs. thousand)", left, 25);
        g.setFont(new Font("SansSerif", Font.PLAIN, 11));
        for (int v = 0; v <= max; v += 20) {                          // grid lines + y labels
            int y = bottom - v * (bottom - top) / max;
            g.setColor(new Color(229, 231, 235));
            g.drawLine(left, y, chart.getWidth() - 20, y);
            g.setColor(Color.GRAY);
            g.drawString(String.valueOf(v), left - 28, y + 4);
        }
        FontMetrics fm = g.getFontMetrics();
        for (int i = 0; i < SALES.length; i++) {
            int h = SALES[i] * (bottom - top) / max;
            int x = left + i * barW + 10;
            g.setColor(PALETTE[0]);
            g.fillRect(x, bottom - h, barW - 20, h);
            g.setColor(Color.BLACK);
            String val = String.valueOf(SALES[i]), m = MONTHS[i];
            g.drawString(val, x + (barW - 20 - fm.stringWidth(val)) / 2, bottom - h - 5);
            g.drawString(m, x + (barW - 20 - fm.stringWidth(m)) / 2, bottom + 15);
        }
        g.drawLine(left, top, left, bottom);
        g.drawLine(left, bottom, chart.getWidth() - 20, bottom);
    }

    private void drawPie(Graphics g) {
        int total = 0;
        for (int s : SALES) total += s;
        int start = 90, size = Math.min(chart.getWidth(), chart.getHeight()) - 80;
        g.setFont(new Font("SansSerif", Font.BOLD, 15));
        g.drawString("Share of half-year sales", 20, 25);
        g.setFont(new Font("SansSerif", Font.PLAIN, 12));
        for (int i = 0; i < SALES.length; i++) {
            int angle = (i == SALES.length - 1) ? 360 - (start - 90) : Math.round(SALES[i] * 360f / total);
            g.setColor(PALETTE[i]);
            g.fillArc(30, 45, size, size, start, angle);
            g.fillRect(size + 60, 60 + i * 25, 14, 14);
            g.setColor(Color.BLACK);
            g.drawString(MONTHS[i] + "  " + Math.round(SALES[i] * 100f / total) + "%", size + 82, 72 + i * 25);
            start += angle;
        }
    }

    public static void main(String[] args) {
        new P05_BarChartCanvas().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit08.P05_BarChartCanvas
This program opens a window. Screenshot(s): screenshots/P05_BarChartCanvas_bars.png, screenshots/P05_BarChartCanvas_pie.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Showing pie chart
*/
