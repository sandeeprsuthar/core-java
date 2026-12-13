package unit06;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * P13 - Extra (java.util.concurrent): thread pools with ExecutorService, Callable and Future.
 * Instead of creating one thread per task, a POOL of 3 threads runs 6 download tasks.
 * Callable returns a result (Runnable cannot); Future.get() waits for it.
 * AtomicInteger is a thread-safe counter without synchronized.
 *
 * Note: which pool thread runs which file can change between runs.
 *
 * @author sandeeprsuthar
 */
public class P13_ExecutorServiceDownloads {

    static final AtomicInteger bytesDownloaded = new AtomicInteger();

    static class DownloadTask implements Callable<Integer> {
        final String file; final int sizeKb;
        DownloadTask(String file, int sizeKb) { this.file = file; this.sizeKb = sizeKb; }

        @Override public Integer call() throws Exception {
            if (file.endsWith(".exe")) throw new SecurityException("blocked unsafe file " + file);
            Thread.sleep(sizeKb);                                   // 1 ms per KB
            bytesDownloaded.addAndGet(sizeKb);
            return sizeKb;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        String[] files = {"syllabus.pdf", "lab-manual.pdf", "setup.exe", "lecture1.mp4", "notes.zip", "photo.jpg"};
        int[] sizes = {120, 340, 500, 900, 260, 80};

        ExecutorService pool = Executors.newFixedThreadPool(3);
        List<Future<Integer>> results = new ArrayList<>();
        long start = System.currentTimeMillis();
        for (int i = 0; i < files.length; i++) results.add(pool.submit(new DownloadTask(files[i], sizes[i])));

        int ok = 0;
        for (int i = 0; i < files.length; i++) {
            try {
                int kb = results.get(i).get(5, TimeUnit.SECONDS);    // waits for THAT task
                System.out.printf("  %-15s %4d KB  done%n", files[i], kb);
                ok++;
            } catch (ExecutionException e) {
                System.out.printf("  %-15s failed: %s%n", files[i], e.getCause().getMessage());
            } catch (java.util.concurrent.TimeoutException e) {
                System.out.printf("  %-15s timed out%n", files[i]);
            }
        }
        pool.shutdown();                                             // no new tasks; finish the queued ones
        pool.awaitTermination(5, TimeUnit.SECONDS);
        long took = System.currentTimeMillis() - start;

        int sequential = 0;
        for (int i = 0; i < sizes.length; i++) if (!files[i].endsWith(".exe")) sequential += sizes[i];
        System.out.println("Downloaded " + ok + " files, " + bytesDownloaded.get() + " KB in total");
        System.out.println("One by one would take ~" + sequential + " ms; the pool of 3 took less: " + (took < sequential));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit06.P13_ExecutorServiceDownloads
--------------------------------------------------------------------------------
  syllabus.pdf     120 KB  done
  lab-manual.pdf   340 KB  done
  setup.exe       failed: blocked unsafe file setup.exe
  lecture1.mp4     900 KB  done
  notes.zip        260 KB  done
  photo.jpg         80 KB  done
Downloaded 5 files, 1700 KB in total
One by one would take ~1700 ms; the pool of 3 took less: true
*/
