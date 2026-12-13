package unit07;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Dialog;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Panel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P03 - Containers: Frame, Panel and Dialog.
 *   Frame  : the main window
 *   Panel  : groups components inside the frame (here: a coloured header panel and a button panel)
 *   Dialog : a pop-up window. MODAL = the user must close it before using the frame again.
 *
 * @author sandeeprsuthar
 */
public class P03_FrameDialogPanel {

    public static void main(String[] args) {
        Frame frame = new Frame("P03 - Frame, Panel and Dialog");
        frame.setSize(460, 260);
        frame.setLocation(40, 40);

        Panel header = new Panel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(new Color(30, 64, 175));
        Label title = new Label("Student Portal");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        header.add(title);

        Label body = new Label("Panels group components; this Frame has two of them.", Label.CENTER);

        Panel buttons = new Panel(new FlowLayout());
        Button logout = new Button("Logout");
        Button about = new Button("About");
        buttons.add(about);
        buttons.add(logout);

        frame.add(header, BorderLayout.NORTH);
        frame.add(body, BorderLayout.CENTER);
        frame.add(buttons, BorderLayout.SOUTH);

        // A modal Dialog: blocks the frame until closed
        Dialog confirm = new Dialog(frame, "Confirm logout", true);
        confirm.setLayout(new FlowLayout());
        confirm.add(new Label("Do you really want to log out?"));
        Button yes = new Button("Yes"), no = new Button("No");
        confirm.add(yes);
        confirm.add(no);
        confirm.setSize(280, 120);
        confirm.setLocation(130, 120);
        yes.addActionListener(e -> { System.out.println("Dialog: Yes clicked - logging out"); confirm.dispose(); frame.dispose(); });
        no.addActionListener(e -> { System.out.println("Dialog: No clicked - staying"); confirm.setVisible(false); });
        confirm.addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { confirm.setVisible(false); }
        });

        // A non-modal information dialog
        about.addActionListener(e -> {
            Dialog info = new Dialog(frame, "About", false);
            info.add(new Label("Core Java practicals by sandeeprsuthar", Label.CENTER));
            info.setSize(300, 100);
            info.setLocation(120, 160);
            info.addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent we) { info.dispose(); } });
            info.setVisible(true);
            System.out.println("About dialog opened (non-modal: the frame still works)");
        });
        logout.addActionListener(e -> {
            System.out.println("Logout clicked - opening modal dialog");
            confirm.setVisible(true);                   // for a modal dialog this call waits until it is hidden
            System.out.println("confirm.setVisible(true) returned only after the modal dialog closed");
        });

        frame.addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { frame.dispose(); }
        });
        frame.setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit07.P03_FrameDialogPanel
This program opens a window. Screenshot(s): screenshots/P03_FrameDialogPanel_about.png, screenshots/P03_FrameDialogPanel_logout.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
About dialog opened (non-modal: the frame still works)
Logout clicked - opening modal dialog
Dialog: Yes clicked - logging out
confirm.setVisible(true) returned only after the modal dialog closed
*/
