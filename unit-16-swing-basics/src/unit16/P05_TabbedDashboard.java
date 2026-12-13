package unit16;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JSlider;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.Timer;

/**
 * P05 - JTabbedPane, JProgressBar, JSlider, javax.swing.Timer and SwingWorker.
 *   Tab 1 "Download": a SwingWorker does slow work in the background and updates a progress bar safely
 *                     (long work must never run on the Event Dispatch Thread, or the window freezes)
 *   Tab 2 "Settings": a JSlider for volume with a live label
 *   Tab 3 "Clock"   : a Swing Timer ticks every second on the EDT
 *
 * @author sandeeprsuthar
 */
public class P05_TabbedDashboard extends JFrame {

    public P05_TabbedDashboard() {
        super("P05 - Tabbed dashboard");
        JTabbedPane tabs = new JTabbedPane();

        JPanel download = new JPanel(new BorderLayout(8, 8));
        download.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JProgressBar bar = new JProgressBar(0, 100);
        bar.setStringPainted(true);
        JTextArea log = new JTextArea(6, 30);
        JButton start = new JButton("Start download");
        start.addActionListener(e -> {
            start.setEnabled(false);
            new SwingWorker<String, Integer>() {
                @Override protected String doInBackground() throws Exception {     // background thread
                    for (int p = 0; p <= 100; p += 20) { Thread.sleep(150); publish(p); }
                    return "lecture-notes.zip";
                }
                @Override protected void process(java.util.List<Integer> chunks) {  // back on the EDT
                    int p = chunks.get(chunks.size() - 1);
                    bar.setValue(p);
                    log.append("progress " + p + "%\n");
                }
                @Override protected void done() {
                    try { log.append("finished: " + get() + "\n"); System.out.println("Download finished: " + get()); }
                    catch (Exception ex) { log.append("failed\n"); }
                    start.setEnabled(true);
                }
            }.execute();
            System.out.println("Download started in a SwingWorker");
        });
        download.add(start, BorderLayout.NORTH);
        download.add(bar, BorderLayout.CENTER);
        download.add(log, BorderLayout.SOUTH);

        JPanel settings = new JPanel(new GridLayout(2, 1, 8, 8));
        settings.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JLabel volume = new JLabel("Volume: 40");
        JSlider slider = new JSlider(0, 100, 40);
        slider.setMajorTickSpacing(25);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.addChangeListener(e -> { volume.setText("Volume: " + slider.getValue()); if (!slider.getValueIsAdjusting()) System.out.println("Volume set to " + slider.getValue()); });
        settings.add(volume);
        settings.add(slider);

        JLabel clock = new JLabel("", JLabel.CENTER);
        clock.setFont(clock.getFont().deriveFont(32f));
        int[] seconds = {0};
        new Timer(1000, e -> clock.setText(String.format("Session %02d:%02d", seconds[0] / 60, ++seconds[0] % 60))).start();

        tabs.addTab("Download", download);
        tabs.addTab("Settings", settings);
        tabs.addTab("Clock", clock);
        tabs.addChangeListener(e -> System.out.println("Tab selected: " + tabs.getTitleAt(tabs.getSelectedIndex())));
        add(tabs);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 320);
        setLocation(40, 40);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new P05_TabbedDashboard().setVisible(true));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit16.P05_TabbedDashboard
This program opens a window. Screenshot(s): screenshots/P05_TabbedDashboard_clock.png, screenshots/P05_TabbedDashboard_download.png
Console output while the window was used (clicks/keys done by a test robot):
--------------------------------------------------------------------------------
Download started in a SwingWorker
Download finished: lecture-notes.zip
Tab selected: Settings
Tab selected: Clock
*/
