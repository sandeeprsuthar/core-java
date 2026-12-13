package unit16;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * P01 - Swing basics (an extra chapter after AWT). Swing components start with J (JFrame, JButton...),
 * are drawn by Java itself ("lightweight"), look the same on every OS and offer many more components.
 *   - build and show the GUI on the Event Dispatch Thread: SwingUtilities.invokeLater(...)
 *   - JFrame.setDefaultCloseOperation(EXIT_ON_CLOSE) replaces AWT's WindowAdapter
 *   - JOptionPane gives ready-made message / confirm / input dialogs
 *
 * @author sandeeprsuthar
 */
public class P01_FirstJFrame extends JFrame {

    private int likes;

    public P01_FirstJFrame() {
        super("P01 - First Swing window");
        JLabel title = new JLabel("Welcome to Swing!", JLabel.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        JLabel counter = new JLabel("Likes: 0", JLabel.CENTER);
        counter.setToolTipText("Click Like to increase");                 // tooltips are a Swing extra

        JButton like = new JButton("Like");
        JButton about = new JButton("About");
        like.addActionListener(e -> { likes++; counter.setText("Likes: " + likes); System.out.println("Like clicked -> " + likes); });
        about.addActionListener(e -> {
            System.out.println("Showing JOptionPane message dialog");
            JOptionPane.showMessageDialog(this, "Core Java practicals\nby sandeeprsuthar", "About", JOptionPane.INFORMATION_MESSAGE);
            System.out.println("Dialog closed");
        });

        JPanel buttons = new JPanel(new FlowLayout());
        buttons.add(like);
        buttons.add(about);
        add(title, BorderLayout.NORTH);
        add(counter, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 220);
        setLocation(40, 40);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new P01_FirstJFrame().setVisible(true));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit16.P01_FirstJFrame
This program opens a window. Screenshot(s): screenshots/P01_FirstJFrame_about.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Like clicked -> 1
Like clicked -> 2
Like clicked -> 3
Showing JOptionPane message dialog
Dialog closed
*/
