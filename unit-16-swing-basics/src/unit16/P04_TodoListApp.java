package unit16;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.KeyEvent;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;

/**
 * P04 - Real world: a to-do list app with JList and DefaultListModel.
 *   - type a task and press Enter (or click Add)
 *   - select a task and click Done to strike it through (custom cell renderer)
 *   - Edit menu: Clear completed (Ctrl+D)
 *
 * @author sandeeprsuthar
 */
public class P04_TodoListApp extends JFrame {

    static class Task {
        final String text; boolean done;
        Task(String text) { this.text = text; }
        @Override public String toString() { return text; }
    }

    private final DefaultListModel<Task> tasks = new DefaultListModel<>();
    private final JList<Task> list = new JList<>(tasks);
    private final JLabel status = new JLabel();

    public P04_TodoListApp() {
        super("P04 - To-do list");
        for (String t : new String[]{"Finish Java lab 10 (threads)", "Revise exception handling", "Pay semester fee"}) tasks.addElement(new Task(t));

        list.setCellRenderer(new DefaultListCellRenderer() {             // how each row is drawn
            @Override public Component getListCellRendererComponent(JList<?> l, Object value, int index, boolean sel, boolean focus) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(l, value, index, sel, focus);
                Task t = (Task) value;
                lbl.setText(t.done ? "<html><strike>" + t.text + "</strike></html>" : t.text);
                lbl.setFont(lbl.getFont().deriveFont(t.done ? Font.ITALIC : Font.PLAIN, 14f));
                return lbl;
            }
        });

        JTextField input = new JTextField();
        JButton add = new JButton("Add"), done = new JButton("Done"), remove = new JButton("Remove");
        Runnable addTask = () -> {
            String text = input.getText().trim();
            if (text.isEmpty()) return;
            tasks.addElement(new Task(text));
            input.setText("");
            System.out.println("Added: " + text);
            refresh();
        };
        input.addActionListener(e -> addTask.run());                       // Enter key
        add.addActionListener(e -> addTask.run());
        done.addActionListener(e -> {
            Task t = list.getSelectedValue();
            if (t != null) { t.done = !t.done; System.out.println((t.done ? "Done: " : "Undone: ") + t.text); list.repaint(); refresh(); }
        });
        remove.addActionListener(e -> {
            int i = list.getSelectedIndex();
            if (i >= 0) { System.out.println("Removed: " + tasks.remove(i).text); refresh(); }
        });

        JMenuBar bar = new JMenuBar();
        JMenu edit = new JMenu("Edit");
        JMenuItem clear = new JMenuItem("Clear completed");
        clear.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_D, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        clear.addActionListener(e -> {
            for (int i = tasks.size() - 1; i >= 0; i--) if (tasks.get(i).done) tasks.remove(i);
            System.out.println("Cleared completed tasks");
            refresh();
        });
        edit.add(clear);
        bar.add(edit);
        setJMenuBar(bar);

        JPanel top = new JPanel(new BorderLayout(5, 5));
        top.add(input, BorderLayout.CENTER);
        top.add(add, BorderLayout.EAST);
        JPanel bottom = new JPanel();
        bottom.add(done);
        bottom.add(remove);
        bottom.add(status);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(list), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
        refresh();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 320);
        setLocation(40, 40);
    }

    private void refresh() {
        int open = 0;
        for (int i = 0; i < tasks.size(); i++) if (!tasks.get(i).done) open++;
        status.setText(open + " open / " + tasks.size() + " total");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new P04_TodoListApp().setVisible(true));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit16.P04_TodoListApp
This program opens a window. Screenshot(s): screenshots/P04_TodoListApp.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Added: Submit OOP assignment
Done: Finish Java lab 10 (threads)
Done: Pay semester fee
*/
