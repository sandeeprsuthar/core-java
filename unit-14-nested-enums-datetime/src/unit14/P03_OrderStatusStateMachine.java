package unit14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/**
 * P03 - Real world: an online order's life cycle as an enum STATE MACHINE.
 * Each status knows which statuses may come next, so illegal jumps (e.g. DELIVERED -> PACKED)
 * are rejected in one place.
 *
 *   PLACED -> CONFIRMED -> PACKED -> SHIPPED -> OUT_FOR_DELIVERY -> DELIVERED -> RETURNED
 *        \-----------\---------\-> CANCELLED (only before shipping)
 *
 * @author sandeeprsuthar
 */
public class P03_OrderStatusStateMachine {

    enum Status {
        PLACED("Order placed"), CONFIRMED("Seller confirmed"), PACKED("Packed"), SHIPPED("Shipped"),
        OUT_FOR_DELIVERY("Out for delivery"), DELIVERED("Delivered"), CANCELLED("Cancelled"), RETURNED("Returned");

        final String label;
        Status(String label) { this.label = label; }

        Set<Status> next() {
            switch (this) {
                case PLACED: return EnumSet.of(CONFIRMED, CANCELLED);
                case CONFIRMED: return EnumSet.of(PACKED, CANCELLED);
                case PACKED: return EnumSet.of(SHIPPED, CANCELLED);
                case SHIPPED: return EnumSet.of(OUT_FOR_DELIVERY);
                case OUT_FOR_DELIVERY: return EnumSet.of(DELIVERED);
                case DELIVERED: return EnumSet.of(RETURNED);
                default: return EnumSet.noneOf(Status.class);          // CANCELLED and RETURNED are final
            }
        }

        boolean isFinal() { return next().isEmpty(); }
    }

    static class Order {
        final String id;
        Status status = Status.PLACED;
        final List<Status> history = new ArrayList<>(Arrays.asList(Status.PLACED));
        Order(String id) { this.id = id; }

        void moveTo(Status target) {
            if (!status.next().contains(target)) {
                System.out.println("  " + id + ": cannot go from " + status + " to " + target + " (allowed: " + status.next() + ")");
                return;
            }
            status = target;
            history.add(target);
            System.out.println("  " + id + ": " + target.label + (target.isFinal() ? "  [final]" : ""));
        }
    }

    public static void main(String[] args) {
        Order a = new Order("ORD-101");
        for (Status s : new Status[]{Status.CONFIRMED, Status.PACKED, Status.SHIPPED, Status.CANCELLED, Status.OUT_FOR_DELIVERY, Status.DELIVERED})
            a.moveTo(s);
        System.out.println("  history: " + a.history);

        System.out.println();
        Order b = new Order("ORD-102");
        b.moveTo(Status.CONFIRMED);
        b.moveTo(Status.CANCELLED);
        b.moveTo(Status.PACKED);
        System.out.println("  history: " + b.history);

        System.out.println("\nTransition table:");
        for (Status s : Status.values()) System.out.printf("  %-17s -> %s%n", s, s.isFinal() ? "(end)" : s.next());
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit14.P03_OrderStatusStateMachine
--------------------------------------------------------------------------------
  ORD-101: Seller confirmed
  ORD-101: Packed
  ORD-101: Shipped
  ORD-101: cannot go from SHIPPED to CANCELLED (allowed: [OUT_FOR_DELIVERY])
  ORD-101: Out for delivery
  ORD-101: Delivered
  history: [PLACED, CONFIRMED, PACKED, SHIPPED, OUT_FOR_DELIVERY, DELIVERED]

  ORD-102: Seller confirmed
  ORD-102: Cancelled  [final]
  ORD-102: cannot go from CANCELLED to PACKED (allowed: [])
  history: [PLACED, CONFIRMED, CANCELLED]

Transition table:
  PLACED            -> [CONFIRMED, CANCELLED]
  CONFIRMED         -> [PACKED, CANCELLED]
  PACKED            -> [SHIPPED, CANCELLED]
  SHIPPED           -> [OUT_FOR_DELIVERY]
  OUT_FOR_DELIVERY  -> [DELIVERED]
  DELIVERED         -> [RETURNED]
  CANCELLED         -> (end)
  RETURNED          -> (end)
*/
