package unit06;

import java.util.LinkedList;
import java.util.Queue;

/**
 * P10 - Inter-thread communication with wait(), notify() and notifyAll(): producer-consumer.
 * Real world: a restaurant. Chefs (producers) put dishes on a counter that holds only 3 plates;
 * waiters (consumers) take them. A chef WAITS when the counter is full; a waiter WAITS when it is empty.
 *
 *   wait()      - release the lock and sleep until notified (must be inside synchronized)
 *   notifyAll() - wake every thread waiting on this object
 *   Always call wait() inside a while loop that re-checks the condition.
 *
 * Note: the exact interleaving of lines changes between runs.
 *
 * @author sandeeprsuthar
 */
public class P10_InterThreadCommunication {

    static class Counter {
        private final Queue<String> plates = new LinkedList<>();
        private final int capacity;
        Counter(int capacity) { this.capacity = capacity; }

        synchronized void put(String dish) throws InterruptedException {
            while (plates.size() == capacity) {
                System.out.println("    counter FULL, " + Thread.currentThread().getName() + " waits");
                wait();
            }
            plates.add(dish);
            System.out.println("  " + Thread.currentThread().getName() + " placed " + dish + "  " + plates);
            notifyAll();                                 // a waiter may be waiting for food
        }

        synchronized String take() throws InterruptedException {
            while (plates.isEmpty()) {
                System.out.println("    counter EMPTY, " + Thread.currentThread().getName() + " waits");
                wait();
            }
            String dish = plates.poll();
            System.out.println("  " + Thread.currentThread().getName() + " served " + dish + "  " + plates);
            notifyAll();                                 // a chef may be waiting for space
            return dish;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter(3);
        String[] menu = {"Paneer Tikka", "Dal Makhani", "Naan", "Biryani", "Gulab Jamun", "Masala Dosa"};

        Thread chef = new Thread(() -> {
            try {
                for (String dish : menu) { counter.put(dish); Thread.sleep(50); }
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }, "Chef");

        Thread waiter = new Thread(() -> {
            try {
                Thread.sleep(300);                       // waiter arrives late, so the counter fills up
                for (int i = 0; i < menu.length; i++) { counter.take(); Thread.sleep(120); }
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }, "Waiter");

        chef.start();
        waiter.start();
        chef.join();
        waiter.join();
        System.out.println("All " + menu.length + " dishes cooked and served without busy-waiting.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit06.P10_InterThreadCommunication
--------------------------------------------------------------------------------
  Chef placed Paneer Tikka  [Paneer Tikka]
  Chef placed Dal Makhani  [Paneer Tikka, Dal Makhani]
  Chef placed Naan  [Paneer Tikka, Dal Makhani, Naan]
    counter FULL, Chef waits
  Waiter served Paneer Tikka  [Dal Makhani, Naan]
  Chef placed Biryani  [Dal Makhani, Naan, Biryani]
    counter FULL, Chef waits
  Waiter served Dal Makhani  [Naan, Biryani]
  Chef placed Gulab Jamun  [Naan, Biryani, Gulab Jamun]
    counter FULL, Chef waits
  Waiter served Naan  [Biryani, Gulab Jamun]
  Chef placed Masala Dosa  [Biryani, Gulab Jamun, Masala Dosa]
  Waiter served Biryani  [Gulab Jamun, Masala Dosa]
  Waiter served Gulab Jamun  [Masala Dosa]
  Waiter served Masala Dosa  []
All 6 dishes cooked and served without busy-waiting.
*/
