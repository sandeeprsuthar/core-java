package unit08;

import java.awt.Button;
import java.awt.Checkbox;
import java.awt.CheckboxGroup;
import java.awt.Choice;
import java.awt.Frame;
import java.awt.Label;
import java.awt.List;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P02 - Checkbox, CheckboxGroup (radio buttons), Choice (drop-down), List and TextArea:
 * a course registration form. Components are placed with a null layout (exact positions) so the
 * form looks the same everywhere; P09 explains null layout.
 *
 * @author sandeeprsuthar
 */
public class P02_RegistrationForm extends Frame {

    private final TextField name = new TextField();
    private final CheckboxGroup gender = new CheckboxGroup();
    private final Checkbox male = new Checkbox("Male", gender, false);
    private final Checkbox female = new Checkbox("Female", gender, false);
    private final Choice branch = new Choice();
    private final List electives = new List(4, true);              // 4 visible rows, multiple selection
    private final Checkbox hostel = new Checkbox("Need hostel");
    private final Checkbox terms = new Checkbox("I accept the rules");
    private final TextArea summary = new TextArea("", 6, 40, TextArea.SCROLLBARS_VERTICAL_ONLY);

    public P02_RegistrationForm() {
        super("P02 - Course registration");
        setLayout(null);
        place(new Label("Name"), 20, 50, 90); place(name, 120, 50, 250);
        place(new Label("Gender"), 20, 85, 90); place(male, 120, 85, 70); place(female, 200, 85, 80);
        place(new Label("Branch"), 20, 120, 90);
        for (String b : new String[]{"Information Technology", "Computer Engineering", "Electronics & Comm.", "Mechanical"}) branch.add(b);
        place(branch, 120, 120, 250);
        place(new Label("Electives"), 20, 155, 90);
        for (String e : new String[]{"Machine Learning", "Cloud Computing", "Cyber Security", "Mobile Apps", "Blockchain"}) electives.add(e);
        electives.setBounds(120, 155, 250, 80);
        add(electives);
        place(hostel, 120, 245, 120); place(terms, 245, 245, 160);
        Button submit = new Button("Register");
        place(submit, 120, 280, 100);
        summary.setEditable(false);
        summary.setBounds(20, 315, 390, 110);
        add(summary);

        submit.addActionListener(e -> register());
        branch.addItemListener(e -> System.out.println("Choice changed: " + branch.getSelectedItem()));
        electives.addItemListener(e -> System.out.println("List selection: " + String.join(", ", electives.getSelectedItems())));
        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(430, 440);
        setLocation(40, 40);
    }

    private void place(java.awt.Component c, int x, int y, int w) {
        c.setBounds(x, y, w, 24);
        add(c);
    }

    private void register() {
        StringBuilder sb = new StringBuilder();
        if (name.getText().trim().isEmpty()) sb.append("* Name is required\n");
        if (gender.getSelectedCheckbox() == null) sb.append("* Select gender\n");
        if (electives.getSelectedItems().length != 2) sb.append("* Choose exactly 2 electives\n");
        if (!terms.getState()) sb.append("* Accept the rules\n");
        if (sb.length() == 0) {
            sb.append("REGISTERED\n")
              .append("Name    : ").append(name.getText().trim()).append('\n')
              .append("Gender  : ").append(gender.getSelectedCheckbox().getLabel()).append('\n')
              .append("Branch  : ").append(branch.getSelectedItem()).append('\n')
              .append("Electives: ").append(String.join(", ", electives.getSelectedItems())).append('\n')
              .append("Hostel  : ").append(hostel.getState() ? "Yes" : "No");
        }
        summary.setText(sb.toString());
        System.out.println("Register clicked ->\n" + sb);
    }

    public static void main(String[] args) {
        new P02_RegistrationForm().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit08.P02_RegistrationForm
This program opens a window. Screenshot(s): screenshots/P02_RegistrationForm.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Register clicked ->
* Name is required
* Select gender
* Choose exactly 2 electives
* Accept the rules

List selection: Machine Learning
List selection: Machine Learning, Cyber Security
Register clicked ->
REGISTERED
Name    : Priya Shah
Gender  : Female
Branch  : Information Technology
Electives: Machine Learning, Cyber Security
Hostel  : Yes
*/
