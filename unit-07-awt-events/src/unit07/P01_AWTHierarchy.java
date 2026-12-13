package unit07;

import java.awt.Button;
import java.awt.Canvas;
import java.awt.Checkbox;
import java.awt.Choice;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.Label;
import java.awt.List;
import java.awt.Panel;
import java.awt.ScrollPane;
import java.awt.Scrollbar;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.Window;
import java.applet.Applet;

/**
 * P01 - The AWT class hierarchy, printed from the real classes using reflection (no window needed).
 *
 *   Object
 *    +-- Component                 (anything visible: has size, position, colours, events)
 *         +-- Button, Label, Canvas, Checkbox, Choice, List, Scrollbar, TextComponent
 *         +-- Container            (a component that HOLDS other components, uses a LayoutManager)
 *              +-- Panel           (plain container, no border/title)
 *              +-- ScrollPane
 *              +-- Window          (top-level, no border/menu)
 *                   +-- Frame      (title bar, border, menu bar - the main application window)
 *                   +-- Dialog     (pop-up window, can be modal)
 *
 * @author sandeeprsuthar
 */
@SuppressWarnings("deprecation")          // java.applet.Applet is deprecated; shown only to complete the hierarchy
public class P01_AWTHierarchy {

    public static void main(String[] args) {
        Class<?>[] classes = {Button.class, Label.class, Canvas.class, Checkbox.class, Choice.class, List.class,
                Scrollbar.class, TextField.class, TextArea.class, Panel.class, Applet.class, ScrollPane.class,
                Window.class, Frame.class, Dialog.class};
        for (Class<?> c : classes) {
            StringBuilder chain = new StringBuilder(c.getSimpleName());
            for (Class<?> p = c.getSuperclass(); p != null; p = p.getSuperclass()) chain.append(" -> ").append(p.getSimpleName());
            System.out.printf("%-11s is a Container? %-5b  %s%n", c.getSimpleName(), java.awt.Container.class.isAssignableFrom(c), chain);
        }
        System.out.println("\nKey points:");
        System.out.println("  Component : the base of every AWT element (paint, setSize, setVisible, add...Listener)");
        System.out.println("  Container : add(component) and setLayout(manager)");
        System.out.println("  Frame     : the usual top-level window; Dialog: a pop-up owned by a Frame; Panel: a group inside a window");
        System.out.println("  AWT components are 'heavyweight': drawn by the operating system, so they look native.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit07.P01_AWTHierarchy
--------------------------------------------------------------------------------
Button      is a Container? false  Button -> Component -> Object
Label       is a Container? false  Label -> Component -> Object
Canvas      is a Container? false  Canvas -> Component -> Object
Checkbox    is a Container? false  Checkbox -> Component -> Object
Choice      is a Container? false  Choice -> Component -> Object
List        is a Container? false  List -> Component -> Object
Scrollbar   is a Container? false  Scrollbar -> Component -> Object
TextField   is a Container? false  TextField -> TextComponent -> Component -> Object
TextArea    is a Container? false  TextArea -> TextComponent -> Component -> Object
Panel       is a Container? true   Panel -> Container -> Component -> Object
Applet      is a Container? true   Applet -> Panel -> Container -> Component -> Object
ScrollPane  is a Container? true   ScrollPane -> Container -> Component -> Object
Window      is a Container? true   Window -> Container -> Component -> Object
Frame       is a Container? true   Frame -> Window -> Container -> Component -> Object
Dialog      is a Container? true   Dialog -> Window -> Container -> Component -> Object

Key points:
  Component : the base of every AWT element (paint, setSize, setVisible, add...Listener)
  Container : add(component) and setLayout(manager)
  Frame     : the usual top-level window; Dialog: a pop-up owned by a Frame; Panel: a group inside a window
  AWT components are 'heavyweight': drawn by the operating system, so they look native.
*/
