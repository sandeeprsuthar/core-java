# Unit 16 (extra): Swing Basics

**Author:** sandeeprsuthar

**Why this extra chapter:** JFrame, JButton, JLabel, JOptionPane, form components, JTable with sorting/filtering, JList, menus, JTabbedPane, JProgressBar, JSlider, Swing Timer and SwingWorker.

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

> Screenshots are in `screenshots/`.

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_FirstJFrame](src/unit16/P01_FirstJFrame.java) | Swing basics (an extra chapter after AWT) |  |
| [P02_SwingRegistrationForm](src/unit16/P02_SwingRegistrationForm.java) | A Swing registration form: JTextField, JPasswordField, JComboBox, JRadioButton + ButtonGroup, JCheckBox, JSpinner,... |  |
| [P03_JTableStudentManager](src/unit16/P03_JTableStudentManager.java) | A student records screen with JTable | Real world |
| [P04_TodoListApp](src/unit16/P04_TodoListApp.java) | A to-do list app with JList and DefaultListModel | Real world |
| [P05_TabbedDashboard](src/unit16/P05_TabbedDashboard.java) | JTabbedPane, JProgressBar, JSlider, javax.swing.Timer and SwingWorker |  |

## Screenshots

**P01 FirstJFrame about**

![P01_FirstJFrame_about.png](screenshots/P01_FirstJFrame_about.png)

**P02 SwingRegistrationForm done**

![P02_SwingRegistrationForm_done.png](screenshots/P02_SwingRegistrationForm_done.png)

**P02 SwingRegistrationForm errors**

![P02_SwingRegistrationForm_errors.png](screenshots/P02_SwingRegistrationForm_errors.png)

**P03 JTableStudentManager filtered**

![P03_JTableStudentManager_filtered.png](screenshots/P03_JTableStudentManager_filtered.png)

**P03 JTableStudentManager sorted**

![P03_JTableStudentManager_sorted.png](screenshots/P03_JTableStudentManager_sorted.png)

**P04 TodoListApp**

![P04_TodoListApp.png](screenshots/P04_TodoListApp.png)

**P05 TabbedDashboard clock**

![P05_TabbedDashboard_clock.png](screenshots/P05_TabbedDashboard_clock.png)

**P05 TabbedDashboard download**

![P05_TabbedDashboard_download.png](screenshots/P05_TabbedDashboard_download.png)

## Run from the command line

From this folder (`unit-16-swing-basics`):

```bash
javac -d out src/unit16/*.java
java -cp out unit16.P01_FirstJFrame
```

Single-file programs can also run directly (Java 11+): `java src/unit16/P01_FirstJFrame.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup).
