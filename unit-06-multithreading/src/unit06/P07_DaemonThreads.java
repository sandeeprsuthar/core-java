package unit06;

/**
 * P07 - Daemon threads: background service threads (auto-save, garbage collector, heartbeat).
 * The JVM exits when only daemon threads are left - it does not wait for them.
 * setDaemon(true) must be called BEFORE start().
 *
 * @author sandeeprsuthar
 */
public class P07_DaemonThreads {

    public static void main(String[] args) throws InterruptedException {
        Thread autoSave = new Thread(() -> {
            int n = 0;
            while (true) {                                      // runs forever...
                System.out.println("  [auto-save] document saved (#" + (++n) + ")");
                try { Thread.sleep(300); } catch (InterruptedException e) { return; }
            }
        }, "AutoSave");
        autoSave.setDaemon(true);                               // ...but as a daemon it will not keep the JVM alive
        autoSave.start();
        System.out.println("AutoSave is daemon? " + autoSave.isDaemon() + ", main is daemon? " + Thread.currentThread().isDaemon());

        System.out.println("User is typing for ~1 second...");
        Thread.sleep(1000);
        try {
            autoSave.setDaemon(false);
        } catch (IllegalThreadStateException e) {
            System.out.println("setDaemon() after start() -> IllegalThreadStateException");
        }
        System.out.println("main finished -> JVM exits and the daemon stops automatically (no more auto-save lines)");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit06.P07_DaemonThreads
--------------------------------------------------------------------------------
AutoSave is daemon? true, main is daemon? false
User is typing for ~1 second...
  [auto-save] document saved (#1)
  [auto-save] document saved (#2)
  [auto-save] document saved (#3)
  [auto-save] document saved (#4)
setDaemon() after start() -> IllegalThreadStateException
main finished -> JVM exits and the daemon stops automatically (no more auto-save lines)
*/
