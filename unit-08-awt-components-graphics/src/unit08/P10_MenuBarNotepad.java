package unit08;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.CheckboxMenuItem;
import java.awt.Dialog;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.awt.MenuShortcut;
import java.awt.ScrollPane;
import java.awt.TextArea;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P10 - MenuBar, Menu, MenuItem, CheckboxMenuItem, keyboard shortcuts, a Dialog, and a ScrollPane:
 * a small notepad.
 *   File  : New (Ctrl+N), Word count, Exit
 *   Format: Bold (check item), Font size submenu
 *   Help  : About (opens a Dialog)
 *
 * @author sandeeprsuthar
 */
public class P10_MenuBarNotepad extends Frame {

    private final TextArea text = new TextArea("Java AWT menus demo.\nUse the menus above: File, Format and Help.\n", 10, 40, TextArea.SCROLLBARS_NONE);
    private final Label status = new Label("Ready");
    private int size = 16;

    public P10_MenuBarNotepad() {
        super("P10 - Notepad with menus");
        MenuBar bar = new MenuBar();

        Menu file = new Menu("File");
        MenuItem newItem = new MenuItem("New", new MenuShortcut(KeyEvent.VK_N));
        MenuItem count = new MenuItem("Word count");
        MenuItem exit = new MenuItem("Exit");
        file.add(newItem);
        file.add(count);
        file.addSeparator();
        file.add(exit);

        Menu format = new Menu("Format");
        CheckboxMenuItem bold = new CheckboxMenuItem("Bold");
        Menu sizes = new Menu("Font size");                         // a submenu
        for (int s : new int[]{12, 16, 22}) {
            MenuItem item = new MenuItem(s + " pt");
            item.addActionListener(e -> { size = s; applyFont(bold.getState()); });
            sizes.add(item);
        }
        format.add(bold);
        format.add(sizes);

        Menu help = new Menu("Help");
        MenuItem about = new MenuItem("About");
        help.add(about);

        bar.add(file);
        bar.add(format);
        bar.add(help);
        setMenuBar(bar);

        newItem.addActionListener(e -> { text.setText(""); setStatus("New document"); });
        count.addActionListener(e -> {
            String t = text.getText().trim();
            setStatus("Words: " + (t.isEmpty() ? 0 : t.split("\\s+").length) + ", characters: " + text.getText().length());
        });
        exit.addActionListener(e -> dispose());
        bold.addItemListener(e -> applyFont(bold.getState()));
        about.addActionListener(e -> showAbout());

        ScrollPane scroll = new ScrollPane(ScrollPane.SCROLLBARS_AS_NEEDED);   // container that scrolls its child
        scroll.add(text);
        add(scroll, BorderLayout.CENTER);
        add(status, BorderLayout.SOUTH);
        applyFont(false);
        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(480, 320);
        setLocation(40, 40);
    }

    private void applyFont(boolean bold) {
        text.setFont(new Font("Monospaced", bold ? Font.BOLD : Font.PLAIN, size));
        setStatus("Font: " + size + " pt" + (bold ? ", bold" : ""));
    }

    private void setStatus(String s) {
        status.setText(s);
        System.out.println("Status: " + s);
    }

    private void showAbout() {
        Dialog d = new Dialog(this, "About", true);
        d.setLayout(new FlowLayout());
        d.add(new Label("Notepad v1.0 - AWT practical by sandeeprsuthar"));
        Button ok = new Button("OK");
        ok.addActionListener(e -> d.dispose());
        d.add(ok);
        d.setSize(330, 110);
        d.setLocation(getX() + 70, getY() + 100);
        System.out.println("About dialog shown");
        d.setVisible(true);
    }

    public static void main(String[] args) {
        new P10_MenuBarNotepad().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit08.P10_MenuBarNotepad
This program opens a window. Screenshot(s): screenshots/P10_MenuBarNotepad_about.png, screenshots/P10_MenuBarNotepad_format.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Status: Font: 16 pt
Status: Font: 16 pt, bold
Status: Words: 12, characters: 65
About dialog shown
*/
