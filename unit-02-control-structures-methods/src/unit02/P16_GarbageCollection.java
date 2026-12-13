package unit02;

import java.lang.ref.WeakReference;

/**
 * P16 - Garbage collection: Java frees memory automatically.
 * An object becomes ELIGIBLE for garbage collection when no live reference points to it:
 *   1. the reference is set to null
 *   2. the reference is pointed to another object
 *   3. the object was created inside a method that has finished (local reference is gone)
 *   4. island of isolation: objects refer only to each other
 * System.gc() only REQUESTS a collection; the JVM decides when it actually runs.
 * (finalize() is deprecated since Java 9 - do not rely on it.)
 *
 * Note: memory numbers differ on every computer and every run.
 *
 * @author sandeeprsuthar
 */
public class P16_GarbageCollection {

    static class Node {
        Node next;
        byte[] data = new byte[1024];
    }

    public static void main(String[] args) throws InterruptedException {
        Runtime rt = Runtime.getRuntime();
        System.out.println("Max heap the JVM may use: " + rt.maxMemory() / (1024 * 1024) + " MB");

        Node a = new Node();
        a = null;                                       // 1) nullified
        Node b = new Node();
        b = new Node();                                 // 2) re-assigned: first Node is now unreachable
        createTemporary();                              // 3) local object of a finished method
        Node x = new Node(), y = new Node();
        x.next = y; y.next = x;                         // 4) island of isolation
        x = null; y = null;
        System.out.println("Four ways an object became unreachable: done (b is still in use: " + (b != null) + ")");

        long before = usedMb(rt);
        byte[][] garbage = new byte[200][];
        for (int i = 0; i < garbage.length; i++) garbage[i] = new byte[512 * 1024];   // ~100 MB
        long withGarbage = usedMb(rt);
        garbage = null;                                  // all 200 arrays become unreachable

        Object tracked = new Object();
        WeakReference<Object> weak = new WeakReference<>(tracked);   // does not keep the object alive
        tracked = null;

        System.gc();                                    // a request, not a command
        Thread.sleep(500);
        long after = usedMb(rt);

        System.out.println("Used memory grew by about 100 MB after allocating: " + (withGarbage - before >= 90));
        System.out.println("Used memory dropped after System.gc(): " + (after < withGarbage));
        System.out.println("Weakly referenced object collected: " + (weak.get() == null));
        System.out.println("Remember: you cannot force GC; you only make objects unreachable.");
    }

    static void createTemporary() {
        Node temp = new Node();                         // becomes unreachable when this method returns
        temp.data[0] = 1;
    }

    static long usedMb(Runtime rt) { return (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024); }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P16_GarbageCollection
--------------------------------------------------------------------------------
Max heap the JVM may use: 1536 MB
Four ways an object became unreachable: done (b is still in use: true)
Used memory grew by about 100 MB after allocating: true
Used memory dropped after System.gc(): true
Weakly referenced object collected: true
Remember: you cannot force GC; you only make objects unreachable.
*/
