package unit16;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

/**
 * P02 - A Swing registration form: JTextField, JPasswordField, JComboBox, JRadioButton + ButtonGroup,
 * JCheckBox, JSpinner, JTextArea in a JScrollPane, titled borders, and validation messages.
 * Compare with the AWT version in unit 8 (P02).
 *
 * @author sandeeprsuthar
 */
public class P02_SwingRegistrationForm extends JFrame {

    private final JTextField name = new JTextField(18), email = new JTextField(18);
    private final JPasswordField password = new JPasswordField(18);
    private final JComboBox<String> branch = new JComboBox<>(new String[]{"Information Technology", "Computer Engineering", "Electronics"});
    private final JRadioButton male = new JRadioButton("Male"), female = new JRadioButton("Female");
    private final JSpinner semester = new JSpinner(new SpinnerNumberModel(5, 1, 8, 1));
    private final JCheckBox hostel = new JCheckBox("Needs hostel"), agree = new JCheckBox("I accept the rules");
    private final JTextArea result = new JTextArea(7, 30);
    private final GridBagConstraints c = new GridBagConstraints();
    private int row;

    public P02_SwingRegistrationForm() {
        super("P02 - Swing registration form");
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Student details"));
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;

        ButtonGroup gender = new ButtonGroup();                  // only one radio button can be selected
        gender.add(male);
        gender.add(female);
        JPanel genderPanel = new JPanel();
        genderPanel.add(male);
        genderPanel.add(female);
        JPanel checks = new JPanel();
        checks.add(hostel);
        checks.add(agree);

        addRow(form, "Name", name);
        addRow(form, "Email", email);
        addRow(form, "Password", password);
        addRow(form, "Branch", branch);
        addRow(form, "Gender", genderPanel);
        addRow(form, "Semester", semester);
        addRow(form, "", checks);
        JButton submit = new JButton("Register");
        addRow(form, "", submit);

        result.setEditable(false);
        result.setBackground(new Color(240, 253, 244));
        c.gridx = 0; c.gridy = row; c.gridwidth = 2; c.fill = GridBagConstraints.BOTH;
        form.add(new JScrollPane(result), c);

        submit.addActionListener(e -> register());
        add(form);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocation(40, 40);
    }

    private void addRow(JPanel p, String label, java.awt.Component comp) {
        c.gridx = 0; c.gridy = row; c.gridwidth = 1; c.fill = GridBagConstraints.NONE;
        p.add(new JLabel(label), c);
        c.gridx = 1;
        p.add(comp, c);
        row++;
    }

    private void register() {
        StringBuilder err = new StringBuilder();
        if (name.getText().trim().length() < 3) err.append("- name must have 3+ letters\n");
        if (!email.getText().matches("[\\w.]+@[\\w]+\\.[a-z.]{2,}")) err.append("- email is invalid\n");
        if (password.getPassword().length < 8) err.append("- password needs 8+ characters\n");
        if (!male.isSelected() && !female.isSelected()) err.append("- choose gender\n");
        if (!agree.isSelected()) err.append("- accept the rules\n");
        String text = err.length() > 0 ? "Please fix:\n" + err
                : "Registered " + name.getText().trim() + " (" + email.getText() + ")\n" + branch.getSelectedItem() + ", semester " + semester.getValue()
                  + (hostel.isSelected() ? ", hostel" : "") + "\nPassword stored as " + password.getPassword().length + " hidden characters";
        result.setText(text);
        result.setForeground(err.length() > 0 ? Color.RED.darker() : new Color(21, 128, 61));
        System.out.println(text);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new P02_SwingRegistrationForm().setVisible(true));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit16.P02_SwingRegistrationForm
This program opens a window. Screenshot(s): screenshots/P02_SwingRegistrationForm_done.png, screenshots/P02_SwingRegistrationForm_errors.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Please fix:
- name must have 3+ letters
- email is invalid
- password needs 8+ characters
- choose gender
- accept the rules

Registered Priya Shah (priya@ddu.ac.in)
Information Technology, semester 5, hostel
Password stored as 10 hidden characters
*/
