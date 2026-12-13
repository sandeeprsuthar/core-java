package unit03;

import java.util.ArrayList;
import java.util.List;

/**
 * P16 - Real world: multi-level parking lot.
 * An abstract Vehicle hierarchy, a Spot class that only fits certain sizes, tickets, and
 * polymorphic parking charges.
 *
 * @author sandeeprsuthar
 */
public class P16_ParkingLotSystem {

    enum Size { SMALL, MEDIUM, LARGE }

    static abstract class Vehicle {
        final String number;
        Vehicle(String number) { this.number = number; }
        abstract Size size();
        abstract int ratePerHour();
        int charge(int hours) { return Math.max(1, hours) * ratePerHour(); }
    }

    static class Bike extends Vehicle {
        Bike(String n) { super(n); }
        Size size() { return Size.SMALL; }
        int ratePerHour() { return 10; }
    }

    static class Car extends Vehicle {
        Car(String n) { super(n); }
        Size size() { return Size.MEDIUM; }
        int ratePerHour() { return 30; }
    }

    static class Bus extends Vehicle {
        Bus(String n) { super(n); }
        Size size() { return Size.LARGE; }
        int ratePerHour() { return 80; }
        @Override int charge(int hours) { return super.charge(hours) + 100; }   // flat cleaning fee
    }

    static class Spot {
        final String id; final Size size; Vehicle parked;
        Spot(String id, Size size) { this.id = id; this.size = size; }
        boolean fits(Vehicle v) { return parked == null && v.size().ordinal() <= size.ordinal(); }
    }

    static class ParkingLot {
        private final List<Spot> spots = new ArrayList<>();
        private int revenue;

        ParkingLot() {
            for (int i = 1; i <= 2; i++) spots.add(new Spot("G-S" + i, Size.SMALL));
            for (int i = 1; i <= 2; i++) spots.add(new Spot("G-M" + i, Size.MEDIUM));
            spots.add(new Spot("G-L1", Size.LARGE));
        }

        String park(Vehicle v) {
            for (Spot s : spots) {                         // smallest fitting spot first (list is ordered by size)
                if (s.fits(v)) { s.parked = v; return "  " + v.getClass().getSimpleName() + " " + v.number + " -> spot " + s.id; }
            }
            return "  " + v.getClass().getSimpleName() + " " + v.number + " -> LOT FULL for " + v.size();
        }

        void leave(String number, int hours) {
            for (Spot s : spots) {
                if (s.parked != null && s.parked.number.equals(number)) {
                    int fee = s.parked.charge(hours);
                    revenue += fee;
                    System.out.println("  " + number + " leaves " + s.id + " after " + hours + " h, pays Rs. " + fee);
                    s.parked = null;
                    return;
                }
            }
        }

        void board() {
            StringBuilder sb = new StringBuilder("  ");
            for (Spot s : spots) sb.append(s.id).append(s.parked == null ? "[ ]" : "[X]").append(' ');
            System.out.println(sb);
        }
    }

    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot();
        Vehicle[] arrivals = {new Bike("GJ07-B-11"), new Car("GJ07-C-22"), new Bike("GJ07-B-33"), new Bike("GJ07-B-44"),
                new Bus("GJ07-Z-55"), new Car("GJ07-C-66"), new Car("GJ07-C-77")};
        System.out.println("Arrivals:");
        for (Vehicle v : arrivals) System.out.println(lot.park(v));
        lot.board();

        System.out.println("\nDepartures:");
        lot.leave("GJ07-C-22", 3);
        lot.leave("GJ07-Z-55", 2);
        lot.leave("GJ07-B-44", 0);
        lot.board();
        System.out.println(lot.park(new Car("GJ07-C-77")));
        System.out.println("Revenue so far: Rs. " + lot.revenue);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P16_ParkingLotSystem
--------------------------------------------------------------------------------
Arrivals:
  Bike GJ07-B-11 -> spot G-S1
  Car GJ07-C-22 -> spot G-M1
  Bike GJ07-B-33 -> spot G-S2
  Bike GJ07-B-44 -> spot G-M2
  Bus GJ07-Z-55 -> spot G-L1
  Car GJ07-C-66 -> LOT FULL for MEDIUM
  Car GJ07-C-77 -> LOT FULL for MEDIUM
  G-S1[X] G-S2[X] G-M1[X] G-M2[X] G-L1[X] 

Departures:
  GJ07-C-22 leaves G-M1 after 3 h, pays Rs. 90
  GJ07-Z-55 leaves G-L1 after 2 h, pays Rs. 260
  GJ07-B-44 leaves G-M2 after 0 h, pays Rs. 10
  G-S1[X] G-S2[X] G-M1[ ] G-M2[ ] G-L1[ ] 
  Car GJ07-C-77 -> spot G-M1
Revenue so far: Rs. 360
*/
