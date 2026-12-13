package unit12;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.function.Predicate;

/**
 * P07 - Real world: a shop's inventory built on a GENERIC repository and several collections.
 *   Repository<ID, T>   - generic class (Map inside) usable for products, suppliers, anything
 *   Map<String, Integer> stock, TreeMap category report, List for low-stock alerts, Deque-free audit log
 *
 * @author sandeeprsuthar
 */
public class P07_InventoryManagement {

    interface Entity<ID> { ID getId(); }

    static class Repository<ID, T extends Entity<ID>> {
        private final Map<ID, T> data = new LinkedHashMap<>();
        void save(T item) { data.put(item.getId(), item); }
        Optional<T> findById(ID id) { return Optional.ofNullable(data.get(id)); }
        List<T> findAll(Predicate<T> filter) {
            List<T> out = new ArrayList<>();
            for (T t : data.values()) if (filter.test(t)) out.add(t);
            return out;
        }
        int count() { return data.size(); }
    }

    static class Product implements Entity<String> {
        final String sku, name, category; final double price; final int reorderLevel;
        Product(String sku, String name, String category, double price, int reorderLevel) {
            this.sku = sku; this.name = name; this.category = category; this.price = price; this.reorderLevel = reorderLevel;
        }
        public String getId() { return sku; }
    }

    static final Repository<String, Product> products = new Repository<>();
    static final Map<String, Integer> stock = new HashMap<>();
    static final List<String> audit = new ArrayList<>();

    public static void main(String[] args) {
        add(new Product("ST-001", "Notebook A4", "Stationery", 60, 50), 120);
        add(new Product("ST-002", "Gel pen", "Stationery", 15, 100), 80);
        add(new Product("EL-001", "USB mouse", "Electronics", 499, 10), 25);
        add(new Product("EL-002", "Earphones", "Electronics", 799, 10), 6);
        add(new Product("BK-001", "Java textbook", "Books", 650, 5), 12);

        sell("ST-002", 30);
        sell("EL-001", 18);
        sell("BK-001", 20);                                 // more than in stock
        sell("XX-999", 1);                                  // unknown product
        restock("EL-002", 20);

        System.out.println("\nLow-stock alerts (stock <= reorder level):");
        for (Product p : products.findAll(p -> stock.get(p.sku) <= p.reorderLevel))
            System.out.printf("  %-7s %-14s stock %3d (reorder at %d)%n", p.sku, p.name, stock.get(p.sku), p.reorderLevel);

        Map<String, Double> valueByCategory = new TreeMap<>();
        for (Product p : products.findAll(p -> true)) valueByCategory.merge(p.category, stock.get(p.sku) * p.price, Double::sum);
        System.out.println("\nStock value by category: ");
        double total = 0;
        for (Map.Entry<String, Double> e : valueByCategory.entrySet()) { System.out.printf("  %-12s Rs. %,10.2f%n", e.getKey(), e.getValue()); total += e.getValue(); }
        System.out.printf("  %-12s Rs. %,10.2f  (%d products)%n", "TOTAL", total, products.count());

        System.out.println("\nAudit log:");
        for (String line : audit) System.out.println("  " + line);
    }

    static void add(Product p, int qty) { products.save(p); stock.put(p.sku, qty); audit.add("ADD     " + p.sku + " qty " + qty); }

    static void sell(String sku, int qty) {
        Optional<Product> p = products.findById(sku);
        if (!p.isPresent()) { System.out.println("Sale failed: unknown SKU " + sku); audit.add("ERROR   unknown " + sku); return; }
        int have = stock.get(sku);
        if (qty > have) { System.out.println("Sale failed: only " + have + " x " + p.get().name + " left"); audit.add("ERROR   short " + sku); return; }
        stock.put(sku, have - qty);
        System.out.printf("Sold %d x %s = Rs. %.2f%n", qty, p.get().name, qty * p.get().price);
        audit.add("SALE    " + sku + " qty " + qty);
    }

    static void restock(String sku, int qty) {
        stock.merge(sku, qty, Integer::sum);
        System.out.println("Restocked " + sku + " +" + qty + " -> " + stock.get(sku));
        audit.add("RESTOCK " + sku + " qty " + qty);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit12.P07_InventoryManagement
--------------------------------------------------------------------------------
Sold 30 x Gel pen = Rs. 450.00
Sold 18 x USB mouse = Rs. 8982.00
Sale failed: only 12 x Java textbook left
Sale failed: unknown SKU XX-999
Restocked EL-002 +20 -> 26

Low-stock alerts (stock <= reorder level):
  ST-002  Gel pen        stock  50 (reorder at 100)
  EL-001  USB mouse      stock   7 (reorder at 10)

Stock value by category: 
  Books        Rs.   7,800.00
  Electronics  Rs.  24,267.00
  Stationery   Rs.   7,950.00
  TOTAL        Rs.  40,017.00  (5 products)

Audit log:
  ADD     ST-001 qty 120
  ADD     ST-002 qty 80
  ADD     EL-001 qty 25
  ADD     EL-002 qty 6
  ADD     BK-001 qty 12
  SALE    ST-002 qty 30
  SALE    EL-001 qty 18
  ERROR   short BK-001
  ERROR   unknown XX-999
  RESTOCK EL-002 qty 20
*/
