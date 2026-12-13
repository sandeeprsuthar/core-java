package unit03;

/**
 * P12 - Interfaces: defining, implementing, multiple interfaces, interface references,
 * constants, default methods and static methods (Java 8).
 * Real world: smart-home devices controlled through common interfaces.
 *
 * @author sandeeprsuthar
 */
public class P12_Interfaces {

    interface Switchable {
        int MAX_DEVICES = 20;                         // implicitly public static final
        void turnOn();                                // implicitly public abstract
        void turnOff();
        boolean isOn();

        default String status() {                     // default method: shared code, can be overridden
            return getClass().getSimpleName() + " is " + (isOn() ? "ON" : "OFF");
        }

        static void turnAllOff(Switchable... devices) {    // static method: belongs to the interface
            for (Switchable d : devices) d.turnOff();
        }
    }

    interface Dimmable { void setLevel(int percent); }

    interface Schedulable { String schedule(String time); }

    static class Light implements Switchable, Dimmable, Schedulable {   // one class, many interfaces
        private boolean on; private int level = 100;
        public void turnOn() { on = true; }
        public void turnOff() { on = false; }
        public boolean isOn() { return on; }
        public void setLevel(int p) { level = Math.max(0, Math.min(100, p)); }
        public String schedule(String time) { return "Light will switch on at " + time; }
        @Override public String status() { return Switchable.super.status() + " at " + level + "%"; }
    }

    static class Fan implements Switchable, Dimmable {
        private boolean on; private int speed;
        public void turnOn() { on = true; speed = 3; }
        public void turnOff() { on = false; speed = 0; }
        public boolean isOn() { return on; }
        public void setLevel(int p) { speed = Math.round(p / 20f); }
        @Override public String status() { return "Fan " + (on ? "ON, speed " + speed : "OFF"); }
    }

    static class AirConditioner implements Switchable, Schedulable {
        private boolean on;
        public void turnOn() { on = true; }
        public void turnOff() { on = false; }
        public boolean isOn() { return on; }
        public String schedule(String time) { return "AC pre-cooling from " + time; }
    }

    public static void main(String[] args) {
        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();
        Switchable[] devices = {light, fan, ac};          // interface references

        for (Switchable d : devices) d.turnOn();
        light.setLevel(40);
        fan.setLevel(100);

        System.out.println("After turning everything on:");
        for (Switchable d : devices) System.out.println("  " + d.status());

        System.out.println("\nOnly Dimmable devices:");
        for (Switchable d : devices) {
            if (d instanceof Dimmable) System.out.println("  " + d.getClass().getSimpleName() + " can be dimmed");
        }

        Schedulable[] timers = {light, ac};
        System.out.println("\nSchedules:");
        for (Schedulable s : timers) System.out.println("  " + s.schedule("18:30"));

        Switchable.turnAllOff(devices);
        System.out.println("\nAfter Switchable.turnAllOff(...):");
        for (Switchable d : devices) System.out.println("  " + d.status());
        System.out.println("Interface constant MAX_DEVICES = " + Switchable.MAX_DEVICES);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P12_Interfaces
--------------------------------------------------------------------------------
After turning everything on:
  Light is ON at 40%
  Fan ON, speed 5
  AirConditioner is ON

Only Dimmable devices:
  Light can be dimmed
  Fan can be dimmed

Schedules:
  Light will switch on at 18:30
  AC pre-cooling from 18:30

After Switchable.turnAllOff(...):
  Light is OFF at 40%
  Fan OFF
  AirConditioner is OFF
Interface constant MAX_DEVICES = 20
*/
