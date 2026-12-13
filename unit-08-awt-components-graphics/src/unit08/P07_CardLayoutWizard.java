package unit08;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.CardLayout;
import java.awt.Checkbox;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * P07 - CardLayout: several panels ("cards") share the same space and only one is visible at a time.
 * Real world: a 3-step installation/registration wizard with Back and Next.
 *   cards.next(container), cards.previous(container), cards.show(container, "name")
 *
 * @author sandeeprsuthar
 */
public class P07_CardLayoutWizard extends Frame {

    private final CardLayout cards = new CardLayout();
    private final Panel deck = new Panel(cards);
    private final Label step = new Label("Step 1 of 3", Label.CENTER);
    private final TextField name = new TextField("Sandeep Suthar");
    private final TextField email = new TextField("sandeep@example.com");
    private final Checkbox agree = new Checkbox("I agree to the terms", true);
    private final Label review = new Label();
    private int current = 1;

    public P07_CardLayoutWizard() {
        super("P07 - CardLayout wizard");
        Panel p1 = new Panel(new GridLayout(3, 1));
        p1.add(new Label("Welcome! This wizard creates your student account.", Label.CENTER));
        p1.add(new Label("Click Next to continue.", Label.CENTER));

        Panel p2 = new Panel(new GridLayout(4, 2, 6, 6));
        p2.add(new Label("Full name")); p2.add(name);
        p2.add(new Label("Email")); p2.add(email);
        p2.add(new Label("")); p2.add(agree);

        Panel p3 = new Panel(new GridLayout(2, 1));
        p3.add(new Label("Review and click Finish:", Label.CENTER));
        p3.add(review);

        deck.add(p1, "welcome");
        deck.add(p2, "details");
        deck.add(p3, "review");

        Panel nav = new Panel();
        Button back = new Button("< Back"), next = new Button("Next >");
        nav.add(back);
        nav.add(next);
        back.addActionListener(e -> move(-1, next));
        next.addActionListener(e -> {
            if (current == 3) { System.out.println("Finished: account created for " + name.getText()); step.setText("Done! Account created."); return; }
            move(1, next);
        });

        step.setFont(new Font("SansSerif", Font.BOLD, 15));
        add(step, BorderLayout.NORTH);
        add(deck, BorderLayout.CENTER);
        add(nav, BorderLayout.SOUTH);
        addWindowListener(new WindowAdapter() { @Override public void windowClosing(WindowEvent e) { dispose(); } });
        setSize(440, 240);
        setLocation(40, 40);
    }

    private void move(int delta, Button next) {
        if (delta > 0 && current == 2 && !agree.getState()) { step.setText("Please accept the terms"); return; }
        current = Math.max(1, Math.min(3, current + delta));
        if (delta > 0) cards.next(deck); else cards.previous(deck);
        if (current == 3) review.setText(name.getText() + " <" + email.getText() + ">");
        next.setLabel(current == 3 ? "Finish" : "Next >");
        step.setText("Step " + current + " of 3");
        System.out.println("Now showing card " + current);
    }

    public static void main(String[] args) {
        new P07_CardLayoutWizard().setVisible(true);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit08.P07_CardLayoutWizard
This program opens a window. Screenshot(s): screenshots/P07_CardLayoutWizard_details.png, screenshots/P07_CardLayoutWizard_finish.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Now showing card 2
Now showing card 3
Finished: account created for Sandeep Suthar
*/
