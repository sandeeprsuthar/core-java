package unit03;

/**
 * P05 - Types of inheritance (IS-A relationship, keyword extends).
 *   Single       : Vehicle <- Car
 *   Multilevel   : Vehicle <- Car <- ElectricCar
 *   Hierarchical : Vehicle <- Car, Vehicle <- Bike, Vehicle <- Truck
 *   Multiple     : NOT allowed with classes (diamond problem); done with interfaces
 *   Hybrid       : a mix, possible with classes + interfaces
 *
 * @author sandeeprsuthar
 */
public class P05_InheritanceTypes {

    static class Vehicle {
        String regNo;
        int wheels;
        Vehicle(String regNo, int wheels) { this.regNo = regNo; this.wheels = wheels; }
        void start() { System.out.println("  " + regNo + ": engine started"); }
        String type() { return "Vehicle"; }
    }

    static class Car extends Vehicle {                          // single
        int seats;
        Car(String regNo, int seats) { super(regNo, 4); this.seats = seats; }
        void playMusic() { System.out.println("  " + regNo + ": playing music"); }
        @Override String type() { return "Car"; }
    }

    static class ElectricCar extends Car {                      // multilevel
        int batteryKwh;
        ElectricCar(String regNo, int seats, int batteryKwh) { super(regNo, seats); this.batteryKwh = batteryKwh; }
        @Override void start() { System.out.println("  " + regNo + ": silent start, battery " + batteryKwh + " kWh"); }
        @Override String type() { return "ElectricCar"; }
    }

    static class Bike extends Vehicle {                         // hierarchical (sibling of Car)
        Bike(String regNo) { super(regNo, 2); }
        @Override String type() { return "Bike"; }
    }

    static class Truck extends Vehicle {
        double loadTons;
        Truck(String regNo, double loadTons) { super(regNo, 6); this.loadTons = loadTons; }
        @Override String type() { return "Truck"; }
    }

    // Multiple inheritance of TYPE through interfaces
    interface GpsEnabled { default String location() { return "23.69 N, 72.86 E"; } }
    interface Insured { default String policy() { return "Comprehensive"; } }

    static class TaxiCab extends Car implements GpsEnabled, Insured {   // hybrid: class + 2 interfaces
        TaxiCab(String regNo) { super(regNo, 4); }
        @Override String type() { return "TaxiCab"; }
    }

    public static void main(String[] args) {
        ElectricCar ev = new ElectricCar("GJ07-EV-1001", 5, 40);
        System.out.println("Multilevel: ElectricCar has fields/methods of Car and Vehicle");
        ev.start();
        ev.playMusic();
        System.out.println("  wheels=" + ev.wheels + ", seats=" + ev.seats + ", battery=" + ev.batteryKwh);

        System.out.println("\nHierarchical: one parent, many children");
        Vehicle[] fleet = {new Car("GJ07-AB-1234", 5), new Bike("GJ07-CD-5678"), new Truck("GJ07-EF-9012", 12.5), ev};
        for (Vehicle v : fleet) System.out.println("  " + v.regNo + " is a " + v.type() + " with " + v.wheels + " wheels");

        System.out.println("\nMultiple/hybrid through interfaces");
        TaxiCab taxi = new TaxiCab("GJ07-TX-4321");
        System.out.println("  " + taxi.type() + " at " + taxi.location() + ", insurance " + taxi.policy());
        System.out.println("  taxi instanceof Car? " + (taxi instanceof Car) + ", Vehicle? " + (taxi instanceof Vehicle)
                + ", GpsEnabled? " + (taxi instanceof GpsEnabled));

        System.out.println("\nWhy no multiple inheritance with classes? If two parents had start() with different code,");
        System.out.println("the child would not know which one to use (the diamond problem). Every class extends exactly");
        System.out.println("one class; Object is at the top: " + ev.getClass().getSuperclass().getSuperclass().getSuperclass().getName());
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P05_InheritanceTypes
--------------------------------------------------------------------------------
Multilevel: ElectricCar has fields/methods of Car and Vehicle
  GJ07-EV-1001: silent start, battery 40 kWh
  GJ07-EV-1001: playing music
  wheels=4, seats=5, battery=40

Hierarchical: one parent, many children
  GJ07-AB-1234 is a Car with 4 wheels
  GJ07-CD-5678 is a Bike with 2 wheels
  GJ07-EF-9012 is a Truck with 6 wheels
  GJ07-EV-1001 is a ElectricCar with 4 wheels

Multiple/hybrid through interfaces
  TaxiCab at 23.69 N, 72.86 E, insurance Comprehensive
  taxi instanceof Car? true, Vehicle? true, GpsEnabled? true

Why no multiple inheritance with classes? If two parents had start() with different code,
the child would not know which one to use (the diamond problem). Every class extends exactly
one class; Object is at the top: java.lang.Object
*/
