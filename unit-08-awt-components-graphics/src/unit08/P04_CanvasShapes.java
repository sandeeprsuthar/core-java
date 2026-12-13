package unit08;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Polygon;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P04 - Lab experiment 7 (part 2): drawing different figures on a Canvas with the Graphics class.
 *   drawLine, drawRect / fillRect, drawRoundRect, draw3DRect, drawOval / fillOval, drawArc / fillArc,
 *   drawPolygon / fillPolygon, drawPolyline, drawString with Font, setColor
 * The (0,0) point is the top-left corner; x grows to the right and y grows DOWN.
 *
 * @author sandeeprsuthar
 */
public class P04_CanvasShapes extends Frame {

    static class ShapesCanvas extends Canvas {
        @Override
        public void paint(Graphics g) {
            g.setFont(new Font("SansSerif", Font.PLAIN, 12));
            label(g, "drawLine", 20, 20);
            g.setColor(Color.BLUE);
            g.drawLine(20, 30, 130, 100);
            g.drawLine(20, 100, 130, 30);

            label(g, "drawRect / fillRect", 160, 20);
            g.setColor(Color.RED);
            g.drawRect(160, 30, 50, 70);
            g.fillRect(220, 30, 50, 70);

            label(g, "drawRoundRect / 3D", 300, 20);
            g.setColor(new Color(22, 163, 74));
            g.drawRoundRect(300, 30, 60, 70, 20, 20);
            g.setColor(Color.LIGHT_GRAY);
            g.fill3DRect(375, 30, 60, 70, true);

            label(g, "drawOval / fillOval (circle)", 20, 130);
            g.setColor(Color.MAGENTA);
            g.drawOval(20, 140, 110, 70);
            g.fillOval(140, 140, 70, 70);

            label(g, "drawArc / fillArc (pie)", 240, 130);
            g.setColor(Color.ORANGE);
            g.drawArc(240, 140, 80, 80, 0, 180);
            g.fillArc(330, 140, 80, 80, 30, 300);

            label(g, "drawPolygon / fillPolygon", 20, 245);
            g.setColor(new Color(30, 64, 175));
            g.drawPolygon(new int[]{70, 120, 100, 40, 20}, new int[]{255, 290, 340, 340, 290}, 5);   // pentagon
            Polygon star = new Polygon();
            for (int i = 0; i < 10; i++) {
                double r = i % 2 == 0 ? 45 : 18, a = Math.PI / 2 + i * Math.PI / 5;
                star.addPoint((int) (200 + r * Math.cos(a)), (int) (300 - r * Math.sin(a)));
            }
            g.setColor(new Color(234, 179, 8));
            g.fillPolygon(star);

            label(g, "drawPolyline (zig-zag)", 270, 245);
            g.setColor(Color.DARK_GRAY);
            g.drawPolyline(new int[]{270, 300, 330, 360, 390, 420}, new int[]{330, 270, 330, 270, 330, 270}, 6);

            g.setColor(new Color(30, 64, 175));
            g.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 22));
            g.drawString("Graphics on a Canvas", 110, 390);
        }

        private void label(Graphics g, String text, int x, int y) {
            g.setColor(Color.BLACK);
            g.drawString(text, x, y);
        }
    }

    public P04_CanvasShapes() {
        super("P04 - Shapes on a Canvas (Lab 7)");
        ShapesCanvas canvas = new ShapesCanvas();
        canvas.setBackground(Color.WHITE);
        add(canvas);
        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(470, 450);
        setLocation(40, 40);
    }

    public static void main(String[] args) {
        new P04_CanvasShapes().setVisible(true);
        System.out.println("Canvas drawn with lines, rectangles, ovals, arcs, polygons, polyline and text");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit08.P04_CanvasShapes
This program opens a window. Screenshot(s): screenshots/P04_CanvasShapes.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Canvas drawn with lines, rectangles, ovals, arcs, polygons, polyline and text
*/
