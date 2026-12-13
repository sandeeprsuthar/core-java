package unit08;

import java.awt.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P01 - Label, TextField and Button: a login form.
 *   Label     : read-only text
 *   TextField : one line of input; setEchoChar('*') hides passwords
 *   Button    : fires an ActionEvent when clicked
 * Locks the account after 3 wrong attempts.
 *
 * @author sandeeprsuthar
 */
public class P01_LoginForm extends Frame {

    private final TextField user = new TextField(16);
    private final TextField pass = new TextField(16);
    private final Label message = new Label("Demo login: admin / java@123", Label.CENTER);
    private int attempts;

    public P01_LoginForm() {
        super("P01 - Login");
        setLayout(new GridLayout(5, 1, 6, 6));
        Label title = new Label("College ERP Login", Label.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(title);
        add(row("Username:", user));
        pass.setEchoChar('*');
        add(row("Password:", pass));

        Panel buttons = new Panel();
        Button login = new Button("Login"), clear = new Button("Clear");
        buttons.add(login);
        buttons.add(clear);
        add(buttons);
        add(message);

        login.addActionListener(e -> check());
        pass.addActionListener(e -> check());                 // Enter in the password field
        clear.addActionListener(e -> { user.setText(""); pass.setText(""); message.setText(" "); user.requestFocus(); });

        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(360, 260);
        setLocation(40, 40);
    }

    private Panel row(String label, TextField field) {
        Panel p = new Panel();
        Label l = new Label(label);
        l.setPreferredSize(new java.awt.Dimension(80, 22));
        p.add(l);
        p.add(field);
        return p;
    }

    private void check() {
        if (attempts >= 3) return;
        String u = user.getText().trim(), p = pass.getText();
        if (u.isEmpty() || p.isEmpty()) {
            show("Please enter username and password", Color.ORANGE.darker());
        } else if (u.equals("admin") && p.equals("java@123")) {
            show("Welcome, " + u + "! Login successful.", new Color(22, 128, 61));
        } else {
            attempts++;
            show(attempts >= 3 ? "Account locked after 3 failed attempts" : "Wrong credentials (" + (3 - attempts) + " attempt(s) left)", Color.RED);
            pass.setText("");
        }
    }

    private void show(String text, Color c) {
        message.setText(text);
        message.setForeground(c);
        System.out.println("Login message: " + text);
    }

    public static void main(String[] args) {
        new P01_LoginForm().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit08.P01_LoginForm
This program opens a window. Screenshot(s): screenshots/P01_LoginForm_fail.png, screenshots/P01_LoginForm_ok.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Login message: Wrong credentials (2 attempt(s) left)
Login message: Welcome, admin! Login successful.
*/
