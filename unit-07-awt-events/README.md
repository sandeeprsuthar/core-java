# Unit 7: Getting Started with Graphic Programming (AWT and events)

**Author:** sandeeprsuthar

**Syllabus topics:** The AWT class hierarchy, containers (Frame, Dialog, Panel), event sources, event classes, event listeners, the delegation event model, handling action, mouse, window and keyboard events, adapter classes.

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

> These programs open windows. Each OUTPUT block lists the console messages printed while a test robot clicked and typed, and the screenshots are in `screenshots/`.

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_AWTHierarchy](src/unit07/P01_AWTHierarchy.java) | The AWT class hierarchy, printed from the real classes using reflection (no window needed) |  |
| [P02_FirstFrame](src/unit07/P02_FirstFrame.java) | The first AWT window |  |
| [P03_FrameDialogPanel](src/unit07/P03_FrameDialogPanel.java) | Containers: Frame, Panel and Dialog |  |
| [P04_ActionEvents](src/unit07/P04_ActionEvents.java) | Handling ACTION events (button clicks, pressing Enter in a text field) |  |
| [P05_MouseListenerFrame](src/unit07/P05_MouseListenerFrame.java) | Lab experiment 6: a program that creates a Frame and implements MouseListener | Lab |
| [P06_KeyboardEvents](src/unit07/P06_KeyboardEvents.java) | Handling KEYBOARD events with KeyListener |  |
| [P07_WindowEvents](src/unit07/P07_WindowEvents.java) | Handling WINDOW events: all seven WindowListener methods are logged |  |
| [P08_AdapterClasses](src/unit07/P08_AdapterClasses.java) | Adapter classes |  |
| [P09_DelegationEventModel](src/unit07/P09_DelegationEventModel.java) | The Delegation Event Model |  |
| [P10_DrawingPad](src/unit07/P10_DrawingPad.java) | A freehand drawing pad | Real world |

## Screenshots

**P02 FirstFrame**

![P02_FirstFrame.png](screenshots/P02_FirstFrame.png)

**P03 FrameDialogPanel about**

![P03_FrameDialogPanel_about.png](screenshots/P03_FrameDialogPanel_about.png)

**P03 FrameDialogPanel logout**

![P03_FrameDialogPanel_logout.png](screenshots/P03_FrameDialogPanel_logout.png)

**P04 ActionEvents**

![P04_ActionEvents.png](screenshots/P04_ActionEvents.png)

**P05 MouseListenerFrame**

![P05_MouseListenerFrame.png](screenshots/P05_MouseListenerFrame.png)

**P06 KeyboardEvents**

![P06_KeyboardEvents.png](screenshots/P06_KeyboardEvents.png)

**P07 WindowEvents**

![P07_WindowEvents.png](screenshots/P07_WindowEvents.png)

**P08 AdapterClasses**

![P08_AdapterClasses.png](screenshots/P08_AdapterClasses.png)

**P09 DelegationEventModel**

![P09_DelegationEventModel.png](screenshots/P09_DelegationEventModel.png)

**P10 DrawingPad**

![P10_DrawingPad.png](screenshots/P10_DrawingPad.png)

## Run from the command line

From this folder (`unit-07-awt-events`):

```bash
javac -d out src/unit07/*.java
java -cp out unit07.P01_AWTHierarchy
```

Single-file programs can also run directly (Java 11+): `java src/unit07/P01_AWTHierarchy.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup).
