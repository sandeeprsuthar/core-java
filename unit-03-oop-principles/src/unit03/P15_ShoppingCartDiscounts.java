package unit03;

import java.util.ArrayList;
import java.util.List;

/**
 * P15 - Real world: shopping cart with different discount rules (polymorphism through an interface).
 * New offers are added as new classes; the cart code never changes (open/closed principle).
 *
 * @author sandeeprsuthar
 */
public class P15_ShoppingCartDiscounts {

    static class Product {
        final String name, category; final double price;
        Product(String name, String category, double price) { this.name = name; this.category = category; this.price = price; }
    }

    static class CartLine {
        final Product product; final int qty;
        CartLine(Product p, int qty) { this.product = p; this.qty = qty; }
        double amount() { return product.price * qty; }
    }

    interface Offer {
        String description();
        double discount(List<CartLine> lines, double subtotal);
    }

    static class FlatPercentOffer implements Offer {
        private final double percent, minCart;
        FlatPercentOffer(double percent, double minCart) { this.percent = percent; this.minCart = minCart; }
        public String description() { return (int) percent + "% off on carts above Rs. " + (int) minCart; }
        public double discount(List<CartLine> lines, double subtotal) { return subtotal >= minCart ? subtotal * percent / 100 : 0; }
    }

    static class BuyXGetYOffer implements Offer {
        private final String productName; private final int buy, free;
        BuyXGetYOffer(String productName, int buy, int free) { this.productName = productName; this.buy = buy; this.free = free; }
        public String description() { return "Buy " + buy + " get " + free + " free on " + productName; }
        public double discount(List<CartLine> lines, double subtotal) {
            for (CartLine l : lines) {
                if (l.product.name.equals(productName)) return (l.qty / (buy + free)) * free * l.product.price;
            }
            return 0;
        }
    }

    static class CategoryOffer implements Offer {
        private final String category; private final double percent;
        CategoryOffer(String category, double percent) { this.category = category; this.percent = percent; }
        public String description() { return (int) percent + "% off on " + category; }
        public double discount(List<CartLine> lines, double subtotal) {
            double d = 0;
            for (CartLine l : lines) if (l.product.category.equals(category)) d += l.amount() * percent / 100;
            return d;
        }
    }

    static class Cart {
        private final List<CartLine> lines = new ArrayList<>();
        void add(Product p, int qty) { lines.add(new CartLine(p, qty)); }

        void checkout(List<Offer> offers) {
            double subtotal = 0;
            for (CartLine l : lines) {
                System.out.printf("  %-18s x%-2d %10.2f%n", l.product.name, l.qty, l.amount());
                subtotal += l.amount();
            }
            System.out.printf("  %-22s %10.2f%n", "Subtotal", subtotal);
            Offer best = null; double bestDiscount = 0;
            for (Offer o : offers) {                                 // same call, different classes
                double d = o.discount(lines, subtotal);
                System.out.printf("    offer: %-38s saves %8.2f%n", o.description(), d);
                if (d > bestDiscount) { bestDiscount = d; best = o; }
            }
            System.out.printf("  Best offer applied: %s%n", best == null ? "none" : best.description());
            System.out.printf("  %-22s %10.2f%n", "TOTAL", subtotal - bestDiscount);
        }
    }

    public static void main(String[] args) {
        List<Offer> offers = new ArrayList<>();
        offers.add(new FlatPercentOffer(10, 3000));
        offers.add(new BuyXGetYOffer("Notebook", 3, 1));
        offers.add(new CategoryOffer("Electronics", 15));

        Cart cart = new Cart();
        cart.add(new Product("Notebook", "Stationery", 60), 8);
        cart.add(new Product("Wireless mouse", "Electronics", 899), 1);
        cart.add(new Product("USB-C cable", "Electronics", 349), 2);
        cart.add(new Product("Backpack", "Bags", 1499), 1);
        System.out.println("Cart:");
        cart.checkout(offers);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P15_ShoppingCartDiscounts
--------------------------------------------------------------------------------
Cart:
  Notebook           x8      480.00
  Wireless mouse     x1      899.00
  USB-C cable        x2      698.00
  Backpack           x1     1499.00
  Subtotal                  3576.00
    offer: 10% off on carts above Rs. 3000        saves   357.60
    offer: Buy 3 get 1 free on Notebook           saves   120.00
    offer: 15% off on Electronics                 saves   239.55
  Best offer applied: 10% off on carts above Rs. 3000
  TOTAL                     3218.40
*/
