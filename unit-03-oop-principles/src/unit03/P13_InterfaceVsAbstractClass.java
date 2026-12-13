package unit03;

/**
 * P13 - Extending interfaces, and interface vs abstract class.
 * An interface can extend several interfaces. A class implementing the child interface must
 * implement every method of the whole chain.
 *
 * @author sandeeprsuthar
 */
public class P13_InterfaceVsAbstractClass {

    interface Readable { String read(); }
    interface Writable { void write(String data); }
    interface Storage extends Readable, Writable {      // interface extending TWO interfaces
        long capacityMb();
    }
    interface EncryptedStorage extends Storage {        // and a chain of extension
        default String algorithm() { return "AES-256"; }
    }

    /** Abstract class: shared STATE and constructor - something an interface cannot have. */
    static abstract class AbstractDisk implements EncryptedStorage {
        protected final StringBuilder data = new StringBuilder();
        protected final String label;
        AbstractDisk(String label) { this.label = label; }
        public String read() { return data.toString(); }
        public void write(String d) { data.append(d).append(' '); log("wrote " + d.length() + " chars"); }
        protected void log(String msg) { System.out.println("  [" + label + "] " + msg); }
    }

    static class SsdDisk extends AbstractDisk {
        SsdDisk() { super("SSD"); }
        public long capacityMb() { return 512_000; }
    }

    static class CloudDrive extends AbstractDisk {
        CloudDrive() { super("Cloud"); }
        public long capacityMb() { return 15_000; }
        @Override public String algorithm() { return "TLS + AES-128"; }
    }

    public static void main(String[] args) {
        EncryptedStorage[] stores = {new SsdDisk(), new CloudDrive()};
        for (EncryptedStorage s : stores) {
            s.write("lab-report.pdf");
            s.write("photo.jpg");
            System.out.println("  read() -> " + s.read() + "| capacity " + s.capacityMb() + " MB | " + s.algorithm());
        }
        Readable r = stores[0];                          // any parent interface type can be used as a reference
        System.out.println("Through a Readable reference: " + r.read());

        System.out.println("\n Feature              | Interface                        | Abstract class");
        System.out.println(" ---------------------+----------------------------------+-------------------------------");
        System.out.println(" Methods              | abstract, default, static        | abstract and concrete");
        System.out.println(" Fields               | only public static final         | any fields (state)");
        System.out.println(" Constructors         | no                               | yes");
        System.out.println(" Multiple inheritance | a class can implement many       | a class can extend only one");
        System.out.println(" Access of members    | public                           | any");
        System.out.println(" Use it for           | a CAPABILITY (can-do: Comparable)| a common BASE (is-a + shared code)");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P13_InterfaceVsAbstractClass
--------------------------------------------------------------------------------
  [SSD] wrote 14 chars
  [SSD] wrote 9 chars
  read() -> lab-report.pdf photo.jpg | capacity 512000 MB | AES-256
  [Cloud] wrote 14 chars
  [Cloud] wrote 9 chars
  read() -> lab-report.pdf photo.jpg | capacity 15000 MB | TLS + AES-128
Through a Readable reference: lab-report.pdf photo.jpg 

 Feature              | Interface                        | Abstract class
 ---------------------+----------------------------------+-------------------------------
 Methods              | abstract, default, static        | abstract and concrete
 Fields               | only public static final         | any fields (state)
 Constructors         | no                               | yes
 Multiple inheritance | a class can implement many       | a class can extend only one
 Access of members    | public                           | any
 Use it for           | a CAPABILITY (can-do: Comparable)| a common BASE (is-a + shared code)
*/
