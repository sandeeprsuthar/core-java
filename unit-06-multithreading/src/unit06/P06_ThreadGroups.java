package unit06;

/**
 * P06 - Thread groups: manage several threads together (count them, list them, interrupt them all,
 * cap their priority). Every thread belongs to a group; main belongs to the "main" group.
 * (In modern code ExecutorService - P13 - is preferred, but ThreadGroup is in the syllabus.)
 *
 * @author sandeeprsuthar
 */
public class P06_ThreadGroups {

    public static void main(String[] args) throws InterruptedException {
        ThreadGroup mainGroup = Thread.currentThread().getThreadGroup();
        System.out.println("main thread's group: " + mainGroup.getName() + ", parent: " + mainGroup.getParent().getName());

        ThreadGroup downloads = new ThreadGroup("Downloads");
        ThreadGroup uploads = new ThreadGroup("Uploads");
        downloads.setMaxPriority(6);                          // threads in this group cannot go above 6

        for (int i = 1; i <= 3; i++) new Thread(downloads, P06_ThreadGroups::work, "dl-" + i).start();
        for (int i = 1; i <= 2; i++) new Thread(uploads, P06_ThreadGroups::work, "ul-" + i).start();
        Thread.sleep(100);

        System.out.println("Active threads in Downloads: " + downloads.activeCount() + ", in Uploads: " + uploads.activeCount());
        Thread[] list = new Thread[downloads.activeCount()];
        downloads.enumerate(list);
        StringBuilder names = new StringBuilder();
        for (Thread t : list) if (t != null) names.append(t.getName()).append(' ');
        System.out.println("Threads in Downloads: " + names.toString().trim());

        Thread test = new Thread(downloads, () -> { }, "dl-test");
        test.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Asked for priority 10 inside Downloads, got: " + test.getPriority());

        System.out.println("User cancels all downloads -> downloads.interrupt()");
        downloads.interrupt();                                 // interrupts every thread in the group
        Thread.sleep(200);
        System.out.println("Active in Downloads now: " + downloads.activeCount() + ", Uploads still running: " + uploads.activeCount());
        uploads.interrupt();
        Thread.sleep(200);
    }

    static void work() {
        try {
            Thread.sleep(5000);                                // a long transfer
        } catch (InterruptedException e) {
            System.out.println("  " + Thread.currentThread().getName() + " cancelled");
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit06.P06_ThreadGroups
--------------------------------------------------------------------------------
main thread's group: main, parent: system
Active threads in Downloads: 3, in Uploads: 2
Threads in Downloads: dl-1 dl-2 dl-3
Asked for priority 10 inside Downloads, got: 6
User cancels all downloads -> downloads.interrupt()
  dl-3 cancelled
  dl-1 cancelled
  dl-2 cancelled
Active in Downloads now: 0, Uploads still running: 2
  ul-2 cancelled
  ul-1 cancelled
*/
