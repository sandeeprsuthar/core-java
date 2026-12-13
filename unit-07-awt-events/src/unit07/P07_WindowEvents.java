package unit07;

import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

/**
 * P07 - Handling WINDOW events: all seven WindowListener methods are logged.
 *   windowOpened, windowClosing (user clicked X), windowClosed (after dispose),
 *   windowIconified / windowDeiconified (minimise / restore), windowActivated / windowDeactivated (focus)
 * Real world: ask to save unsaved work before closing.
 *
 * @author sandeeprsuthar
 */
public class P07_WindowEvents extends Frame implements WindowListener {

    private boolean unsaved = true;
    private final Label info = new Label("Document has UNSAVED changes");

    public P07_WindowEvents() {
        super("P07 - Window events");
        setLayout(new FlowLayout());
        add(info);
        Button save = new Button("Save");
        save.addActionListener(e -> { unsaved = false; info.setText("All changes saved"); System.out.println("Saved"); });
        add(save);
        Button minimise = new Button("Minimise");
        minimise.addActionListener(e -> setExtendedState(Frame.ICONIFIED));
        add(minimise);
        addWindowListener(this);
        setSize(380, 160);
        setLocation(40, 40);
    }

    @Override public void windowOpened(WindowEvent e) { System.out.println("windowOpened"); }
    @Override public void windowClosing(WindowEvent e) {
        System.out.println("windowClosing (X clicked)");
        if (unsaved) {
            System.out.println("  -> unsaved changes! auto-saving before exit");
            unsaved = false;
        }
        dispose();
    }
    @Override public void windowClosed(WindowEvent e) { System.out.println("windowClosed - program can end now"); }
    @Override public void windowIconified(WindowEvent e) { System.out.println("windowIconified (minimised) - pause animations"); }
    @Override public void windowDeiconified(WindowEvent e) { System.out.println("windowDeiconified (restored)"); }
    @Override public void windowActivated(WindowEvent e) { System.out.println("windowActivated (got focus)"); }
    @Override public void windowDeactivated(WindowEvent e) { System.out.println("windowDeactivated (lost focus)"); }

    public static void main(String[] args) {
        new P07_WindowEvents().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit07.P07_WindowEvents
This program opens a window. Screenshot(s): screenshots/P07_WindowEvents.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
windowOpened
windowActivated (got focus)
Saved
windowClosing (X clicked)
windowDeactivated (lost focus)
windowClosed - program can end now
*/
