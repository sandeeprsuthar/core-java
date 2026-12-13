package unit06;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * P12 - Real world: movie ticket booking with many users clicking "Book" at the same moment.
 * Without synchronization the same seat can be sold twice; with it, each seat is sold once.
 *
 * Note: thread scheduling differs between runs, so WHO gets which seat changes. The totals do not.
 *
 * @author sandeeprsuthar
 */
public class P12_TicketBookingSystem {

    static class Show {
        private final String[] seats;                   // null = free, otherwise the customer name
        private final boolean safe;
        Show(int count, boolean safe) { seats = new String[count]; this.safe = safe; }

        int book(String customer) {
            if (safe) { synchronized (this) { return tryBook(customer); } }
            return tryBook(customer);
        }

        private int tryBook(String customer) {
            for (int i = 0; i < seats.length; i++) {
                if (seats[i] == null) {
                    pause(1);                            // time for payment - another thread may slip in here
                    seats[i] = customer;
                    return i + 1;
                }
            }
            return -1;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        for (boolean safe : new boolean[]{false, true}) {
            Show show = new Show(5, safe);
            List<String> receipts = Collections.synchronizedList(new ArrayList<String>());
            List<Thread> users = new ArrayList<>();
            for (int u = 1; u <= 8; u++) {
                String name = "User" + u;
                Thread t = new Thread(() -> {
                    int seat = show.book(name);
                    receipts.add(seat > 0 ? "seat " + seat : "SOLD OUT");
                }, name);
                users.add(t);
            }
            for (Thread t : users) t.start();
            for (Thread t : users) t.join();

            long confirmed = receipts.stream().filter(r -> r.startsWith("seat")).count();
            long distinctSeats = receipts.stream().filter(r -> r.startsWith("seat")).distinct().count();
            System.out.println(safe ? "WITH synchronized:" : "WITHOUT synchronization:");
            System.out.println("  tickets confirmed: " + confirmed + ", different seats sold: " + distinctSeats + ", sold-out messages: " + (receipts.size() - confirmed));
            System.out.println("  " + (confirmed == distinctSeats ? "correct - one ticket per seat" : "DOUBLE BOOKING - " + (confirmed - distinctSeats) + " seat(s) sold twice!"));
        }
    }

    static void pause(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit06.P12_TicketBookingSystem
--------------------------------------------------------------------------------
WITHOUT synchronization:
  tickets confirmed: 8, different seats sold: 1, sold-out messages: 0
  DOUBLE BOOKING - 7 seat(s) sold twice!
WITH synchronized:
  tickets confirmed: 5, different seats sold: 5, sold-out messages: 3
  correct - one ticket per seat
*/
