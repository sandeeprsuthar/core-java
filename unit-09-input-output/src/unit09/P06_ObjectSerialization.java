package unit09;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * P06 - Object serialization: save whole objects to a file (ObjectOutputStream) and load them back
 * (ObjectInputStream). The class must implement Serializable. Fields marked 'transient' are NOT saved
 * (passwords, caches). serialVersionUID identifies the class version.
 * Real world: save a shopping cart so it is still there next time the app starts.
 *
 * @author sandeeprsuthar
 */
public class P06_ObjectSerialization {

    static class CartItem implements Serializable {
        private static final long serialVersionUID = 1L;
        final String product; final int qty; final double price;
        CartItem(String product, int qty, double price) { this.product = product; this.qty = qty; this.price = price; }
        @Override public String toString() { return qty + " x " + product + " @ " + price; }
    }

    static class Cart implements Serializable {
        private static final long serialVersionUID = 1L;
        final String user;
        transient String sessionToken;                          // not saved
        final List<CartItem> items = new ArrayList<>();
        Cart(String user, String token) { this.user = user; this.sessionToken = token; }
        double total() { double t = 0; for (CartItem i : items) t += i.qty * i.price; return t; }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        new File("output").mkdirs();
        Cart cart = new Cart("sandeep", "tok-7f3a9c");
        cart.items.add(new CartItem("Java book", 1, 650));
        cart.items.add(new CartItem("Notebook", 5, 60));
        cart.items.add(new CartItem("Pen drive 64GB", 1, 549));

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("output/cart.ser"))) {
            out.writeObject(cart);                              // the whole object graph (cart + list + items)
        }
        System.out.println("Saved cart of " + cart.user + " with " + cart.items.size() + " items, total " + cart.total()
                + " -> output/cart.ser (" + new File("output/cart.ser").length() + " bytes)");

        Cart loaded;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("output/cart.ser"))) {
            loaded = (Cart) in.readObject();
        }
        System.out.println("\nLoaded cart (as if the app restarted):");
        System.out.println("  user         = " + loaded.user);
        for (CartItem i : loaded.items) System.out.println("  item         = " + i);
        System.out.println("  total        = " + loaded.total());
        System.out.println("  sessionToken = " + loaded.sessionToken + "  (transient field was not saved)");
        System.out.println("  same object? " + (loaded == cart) + ", equal data? " + (loaded.total() == cart.total()));

        System.out.println("\nNote: Java serialization is fine for learning and local files; for data shared with other");
        System.out.println("systems use text formats like CSV or JSON, and never deserialize untrusted files.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit09.P06_ObjectSerialization
--------------------------------------------------------------------------------
Saved cart of sandeep with 3 items, total 1499.0 -> output/cart.ser (348 bytes)

Loaded cart (as if the app restarted):
  user         = sandeep
  item         = 1 x Java book @ 650.0
  item         = 5 x Notebook @ 60.0
  item         = 1 x Pen drive 64GB @ 549.0
  total        = 1499.0
  sessionToken = null  (transient field was not saved)
  same object? false, equal data? true

Note: Java serialization is fine for learning and local files; for data shared with other
systems use text formats like CSV or JSON, and never deserialize untrusted files.
*/
