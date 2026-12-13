package unit07;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Panel;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * P10 - Real world: a freehand drawing pad.
 * Mouse pressed starts a stroke, mouse dragged adds points, buttons choose the colour, Undo removes the
 * last stroke and Clear empties the canvas. Uses MouseAdapter (pressed + dragged), ActionListener lambdas,
 * a Canvas and a Panel.
 *
 * @author sandeeprsuthar
 */
public class P10_DrawingPad extends Frame {

    static class Stroke {
        final Color color; final List<Point> points = new ArrayList<>();
        Stroke(Color c) { color = c; }
    }

    private final List<Stroke> strokes = new ArrayList<>();
    private Color current = Color.BLACK;
    private final Canvas canvas = new Canvas() {
        @Override public void paint(Graphics g) {
            for (Stroke s : strokes) {
                g.setColor(s.color);
                for (int i = 1; i < s.points.size(); i++) {
                    Point a = s.points.get(i - 1), b = s.points.get(i);
                    g.drawLine(a.x, a.y, b.x, b.y);
                    g.drawLine(a.x + 1, a.y, b.x + 1, b.y);        // thicker line
                }
            }
        }
    };

    public P10_DrawingPad() {
        super("P10 - Drawing pad");
        Panel tools = new Panel();
        String[] names = {"Black", "Red", "Blue", "Green"};
        Color[] colors = {Color.BLACK, Color.RED, Color.BLUE, new Color(22, 163, 74)};
        for (int i = 0; i < names.length; i++) {
            Button b = new Button(names[i]);
            Color c = colors[i];
            b.setForeground(c);
            b.addActionListener(e -> { current = c; System.out.println("colour -> " + e.getActionCommand()); });
            tools.add(b);
        }
        Button undo = new Button("Undo"), clear = new Button("Clear");
        undo.addActionListener(e -> { if (!strokes.isEmpty()) strokes.remove(strokes.size() - 1); System.out.println("undo -> " + strokes.size() + " stroke(s)"); canvas.repaint(); });
        clear.addActionListener(e -> { strokes.clear(); System.out.println("clear"); canvas.repaint(); });
        tools.add(undo);
        tools.add(clear);

        canvas.setBackground(Color.WHITE);
        MouseAdapter pen = new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e) { strokes.add(new Stroke(current)); strokes.get(strokes.size() - 1).points.add(e.getPoint()); }
            @Override public void mouseDragged(MouseEvent e) { strokes.get(strokes.size() - 1).points.add(e.getPoint()); canvas.repaint(); }
            @Override public void mouseReleased(MouseEvent e) { System.out.println("stroke finished with " + strokes.get(strokes.size() - 1).points.size() + " points"); }
        };
        canvas.addMouseListener(pen);
        canvas.addMouseMotionListener(pen);

        add(tools, BorderLayout.NORTH);
        add(canvas, BorderLayout.CENTER);
        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(520, 380);
        setLocation(40, 40);
    }

    public static void main(String[] args) {
        new P10_DrawingPad().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit07.P10_DrawingPad
This program opens a window. Screenshot(s): screenshots/P10_DrawingPad.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
stroke finished with 9 points
colour -> Red
stroke finished with 11 points
colour -> Blue
stroke finished with 11 points
*/
