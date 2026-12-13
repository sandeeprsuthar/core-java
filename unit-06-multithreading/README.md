# Unit 6: Multithreading

**Author:** sandeeprsuthar

**Syllabus topics:** Multithreading and multitasking, thread life cycle and states, creating threads, priorities, thread groups, daemon threads, interrupting threads, synchronization, inter-thread communication (plus deadlock and ExecutorService).

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

> Threads run in parallel, so the ORDER of some output lines can differ between runs; totals and results stay the same.

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_MultitaskingVsMultithreading](src/unit06/P01_MultitaskingVsMultithreading.java) | Multitasking vs multithreading, and the main thread |  |
| [P02_CreatingThreads](src/unit06/P02_CreatingThreads.java) | Three ways to create a thread |  |
| [P03_ThreadLifeCycle](src/unit06/P03_ThreadLifeCycle.java) | Thread life cycle and thread states (Thread.State) |  |
| [P04_SleepJoinYield](src/unit06/P04_SleepJoinYield.java) | Controlling threads: sleep(), join(), join(timeout), yield() and isAlive() |  |
| [P05_ThreadPriorities](src/unit06/P05_ThreadPriorities.java) | Thread priorities: MIN_PRIORITY (1), NORM_PRIORITY (5, default), MAX_PRIORITY (10) |  |
| [P06_ThreadGroups](src/unit06/P06_ThreadGroups.java) | Thread groups: manage several threads together (count them, list them, interrupt them all, cap their priority) |  |
| [P07_DaemonThreads](src/unit06/P07_DaemonThreads.java) | Daemon threads: background service threads (auto-save, garbage collector, heartbeat) |  |
| [P08_InterruptingThreads](src/unit06/P08_InterruptingThreads.java) | Interrupting threads: the polite way to ask a thread to stop |  |
| [P09_Synchronization](src/unit06/P09_Synchronization.java) | Synchronizing threads |  |
| [P10_InterThreadCommunication](src/unit06/P10_InterThreadCommunication.java) | Inter-thread communication with wait(), notify() and notifyAll(): producer-consumer |  |
| [P11_DeadlockAndAvoidance](src/unit06/P11_DeadlockAndAvoidance.java) | Deadlock and how to avoid it |  |
| [P12_TicketBookingSystem](src/unit06/P12_TicketBookingSystem.java) | Movie ticket booking with many users clicking "Book" at the same moment | Real world |
| [P13_ExecutorServiceDownloads](src/unit06/P13_ExecutorServiceDownloads.java) | Extra (java.util.concurrent): thread pools with ExecutorService, Callable and Future |  |
| [P14_BankAccountConcurrency](src/unit06/P14_BankAccountConcurrency.java) | A joint bank account used by several family members at the same time | Real world |

## Run from the command line

From this folder (`unit-06-multithreading`):

```bash
javac -d out src/unit06/*.java
java -cp out unit06.P01_MultitaskingVsMultithreading
```

Single-file programs can also run directly (Java 11+): `java src/unit06/P01_MultitaskingVsMultithreading.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup).
