# Unit 8: Creating User Interface and Advanced Graphics

**Author:** sandeeprsuthar

**Syllabus topics:** Labels, Button, Canvas, Scrollbars, text components, Checkbox, CheckboxGroup, Choice, List, Panels, ScrollPane, Dialogs, MenuBar, Graphics, layout managers (Border, Grid, Flow, Card, GridBag, no layout).

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

> `CalculatorEngine.java` holds the calculator logic shared by P11 and P13. Screenshots are in `screenshots/`.

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_LoginForm](src/unit08/P01_LoginForm.java) | Label, TextField and Button: a login form |  |
| [P02_RegistrationForm](src/unit08/P02_RegistrationForm.java) | Checkbox, CheckboxGroup (radio buttons), Choice (drop-down), List and TextArea: a course registration form |  |
| [P03_ScrollbarColorMixer](src/unit08/P03_ScrollbarColorMixer.java) | Scrollbar and AdjustmentListener: an RGB colour mixer with a Canvas preview |  |
| [P04_CanvasShapes](src/unit08/P04_CanvasShapes.java) | Lab experiment 7 (part 2): drawing different figures on a Canvas with the Graphics class | Lab |
| [P05_BarChartCanvas](src/unit08/P05_BarChartCanvas.java) | A bar chart of monthly sales drawn with Graphics, plus a pie-chart view | Real world |
| [P06_FlowBorderGridLayouts](src/unit08/P06_FlowBorderGridLayouts.java) | Layout managers decide the size and position of components |  |
| [P07_CardLayoutWizard](src/unit08/P07_CardLayoutWizard.java) | CardLayout: several panels ("cards") share the same space and only one is visible at a time |  |
| [P08_GridBagLayoutForm](src/unit08/P08_GridBagLayoutForm.java) | GridBagLayout: the most flexible AWT layout |  |
| [P09_NullLayout](src/unit08/P09_NullLayout.java) | No layout manager (absolute positioning): setLayout(null) and setBounds(x, y, width, height) |  |
| [P10_MenuBarNotepad](src/unit08/P10_MenuBarNotepad.java) | MenuBar, Menu, MenuItem, CheckboxMenuItem, keyboard shortcuts, a Dialog, and a ScrollPane: a small notepad |  |
| [P11_CalculatorGridLayout](src/unit08/P11_CalculatorGridLayout.java) | Lab experiment 7 (part 1): a GUI calculator using GridLayout (5 rows x 4 columns of buttons) | Lab |
| [P12_TrafficLightGridBag](src/unit08/P12_TrafficLightGridBag.java) | Lab experiment 8 (part 1): traffic-light simulation laid out with GridBagLayout | Lab |
| [P13_CalculatorGridBag](src/unit08/P13_CalculatorGridBag.java) | Lab experiment 8 (part 2): a calculator laid out with GridBagLayout | Lab |

## Screenshots

**P01 LoginForm fail**

![P01_LoginForm_fail.png](screenshots/P01_LoginForm_fail.png)

**P01 LoginForm ok**

![P01_LoginForm_ok.png](screenshots/P01_LoginForm_ok.png)

**P02 RegistrationForm**

![P02_RegistrationForm.png](screenshots/P02_RegistrationForm.png)

**P03 ScrollbarColorMixer**

![P03_ScrollbarColorMixer.png](screenshots/P03_ScrollbarColorMixer.png)

**P04 CanvasShapes**

![P04_CanvasShapes.png](screenshots/P04_CanvasShapes.png)

**P05 BarChartCanvas bars**

![P05_BarChartCanvas_bars.png](screenshots/P05_BarChartCanvas_bars.png)

**P05 BarChartCanvas pie**

![P05_BarChartCanvas_pie.png](screenshots/P05_BarChartCanvas_pie.png)

**P06 FlowBorderGridLayouts**

![P06_FlowBorderGridLayouts.png](screenshots/P06_FlowBorderGridLayouts.png)

**P07 CardLayoutWizard details**

![P07_CardLayoutWizard_details.png](screenshots/P07_CardLayoutWizard_details.png)

**P07 CardLayoutWizard finish**

![P07_CardLayoutWizard_finish.png](screenshots/P07_CardLayoutWizard_finish.png)

**P08 GridBagLayoutForm**

![P08_GridBagLayoutForm.png](screenshots/P08_GridBagLayoutForm.png)

**P09 NullLayout**

![P09_NullLayout.png](screenshots/P09_NullLayout.png)

**P10 MenuBarNotepad about**

![P10_MenuBarNotepad_about.png](screenshots/P10_MenuBarNotepad_about.png)

**P10 MenuBarNotepad format**

![P10_MenuBarNotepad_format.png](screenshots/P10_MenuBarNotepad_format.png)

**P11 CalculatorGridLayout**

![P11_CalculatorGridLayout.png](screenshots/P11_CalculatorGridLayout.png)

**P12 TrafficLightGridBag auto**

![P12_TrafficLightGridBag_auto.png](screenshots/P12_TrafficLightGridBag_auto.png)

**P12 TrafficLightGridBag manual**

![P12_TrafficLightGridBag_manual.png](screenshots/P12_TrafficLightGridBag_manual.png)

**P12 TrafficLightGridBag pedestrian**

![P12_TrafficLightGridBag_pedestrian.png](screenshots/P12_TrafficLightGridBag_pedestrian.png)

**P13 CalculatorGridBag**

![P13_CalculatorGridBag.png](screenshots/P13_CalculatorGridBag.png)

## Run from the command line

From this folder (`unit-08-awt-components-graphics`):

```bash
javac -d out src/unit08/*.java
java -cp out unit08.CalculatorEngine
```

Single-file programs can also run directly (Java 11+): `java src/unit08/CalculatorEngine.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup).
