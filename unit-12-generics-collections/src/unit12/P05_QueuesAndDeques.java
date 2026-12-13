package unit12;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * P05 - Queue, Deque and PriorityQueue.
 *   Queue (FIFO)    : offer() adds at the back, poll() removes from the front, peek() looks
 *   Deque           : add/remove at BOTH ends -> works as a queue or as a STACK (push/pop, LIFO)
 *   PriorityQueue   : poll() always returns the highest-priority element, not the oldest
 * Real world: printer queue, browser back button, hospital emergency triage.
 *
 * @author sandeeprsuthar
 */
public class P05_QueuesAndDeques {

    static class Patient implements Comparable<Patient> {
        final String name; final int severity; final int arrival;      // severity 1 = critical
        Patient(String name, int severity, int arrival) { this.name = name; this.severity = severity; this.arrival = arrival; }
        @Override public int compareTo(Patient o) {
            return severity != o.severity ? Integer.compare(severity, o.severity) : Integer.compare(arrival, o.arrival);
        }
        @Override public String toString() { return name + "(sev " + severity + ")"; }
    }

    public static void main(String[] args) {
        Queue<String> printer = new LinkedList<>();
        printer.offer("marksheet.pdf");
        printer.offer("hall-ticket.pdf");
        printer.offer("fee-receipt.pdf");
        System.out.println("Printer queue: " + printer + ", next: " + printer.peek());
        while (!printer.isEmpty()) System.out.println("  printing " + printer.poll());
        System.out.println("poll() on empty queue returns " + printer.poll() + " (remove() would throw)");

        Deque<String> back = new ArrayDeque<>();                     // used as a STACK
        for (String page : new String[]{"google.com", "ddu.ac.in", "ddu.ac.in/it", "ddu.ac.in/it/results"}) {
            back.push(page);
            System.out.println("visit " + page);
        }
        System.out.println("Back button: " + back.pop() + " -> now on " + back.peek());
        System.out.println("Back button: " + back.pop() + " -> now on " + back.peek());

        Deque<Integer> window = new ArrayDeque<>();                   // used at both ends: last 3 readings
        for (int temp : new int[]{30, 31, 33, 36, 35}) {
            window.offerLast(temp);
            if (window.size() > 3) window.pollFirst();
            System.out.println("readings window " + window);
        }

        PriorityQueue<Patient> er = new PriorityQueue<>();
        er.add(new Patient("Ramesh (fever)", 3, 1));
        er.add(new Patient("Sita (heart attack)", 1, 2));
        er.add(new Patient("Kiran (fracture)", 2, 3));
        er.add(new Patient("Meena (cut finger)", 4, 4));
        er.add(new Patient("Arjun (stroke)", 1, 5));
        System.out.println("\nEmergency room - treated by severity, then by arrival:");
        int slot = 1;
        while (!er.isEmpty()) System.out.println("  " + slot++ + ". " + er.poll());

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(java.util.Collections.reverseOrder());
        for (int n : new int[]{45, 12, 99, 67, 3}) maxHeap.add(n);
        System.out.println("Top 3 scores with a max-heap: " + maxHeap.poll() + ", " + maxHeap.poll() + ", " + maxHeap.poll());
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit12.P05_QueuesAndDeques
--------------------------------------------------------------------------------
Printer queue: [marksheet.pdf, hall-ticket.pdf, fee-receipt.pdf], next: marksheet.pdf
  printing marksheet.pdf
  printing hall-ticket.pdf
  printing fee-receipt.pdf
poll() on empty queue returns null (remove() would throw)
visit google.com
visit ddu.ac.in
visit ddu.ac.in/it
visit ddu.ac.in/it/results
Back button: ddu.ac.in/it/results -> now on ddu.ac.in/it
Back button: ddu.ac.in/it -> now on ddu.ac.in
readings window [30]
readings window [30, 31]
readings window [30, 31, 33]
readings window [31, 33, 36]
readings window [33, 36, 35]

Emergency room - treated by severity, then by arrival:
  1. Sita (heart attack)(sev 1)
  2. Arjun (stroke)(sev 1)
  3. Kiran (fracture)(sev 2)
  4. Ramesh (fever)(sev 3)
  5. Meena (cut finger)(sev 4)
Top 3 scores with a max-heap: 99, 67, 45
*/
