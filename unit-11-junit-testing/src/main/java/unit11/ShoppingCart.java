package unit11;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Class under test for T05 (nested tests): a shopping cart with coupons and delivery charges.
 *   - SAVE10 gives 10% off (max Rs. 500); FLAT200 gives Rs. 200 off carts of Rs. 1000 or more
 *   - delivery is free from Rs. 499, otherwise Rs. 49
 *
 * @author sandeeprsuthar
 */
public class ShoppingCart {

    private final Map<String, Integer> qty = new LinkedHashMap<>();
    private final Map<String, Double> price = new LinkedHashMap<>();
    private String coupon;

    public void add(String item, double unitPrice, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");
        if (unitPrice < 0) throw new IllegalArgumentException("Price cannot be negative");
        qty.merge(item, quantity, Integer::sum);
        price.put(item, unitPrice);
    }

    public void remove(String item) {
        if (qty.remove(item) == null) throw new IllegalArgumentException("Not in cart: " + item);
        price.remove(item);
    }

    public int itemCount() {
        int n = 0;
        for (int q : qty.values()) n += q;
        return n;
    }

    public boolean isEmpty() { return qty.isEmpty(); }

    public double subtotal() {
        double s = 0;
        for (String item : qty.keySet()) s += qty.get(item) * price.get(item);
        return s;
    }

    public void applyCoupon(String code) {
        if (!"SAVE10".equals(code) && !"FLAT200".equals(code)) throw new IllegalArgumentException("Invalid coupon: " + code);
        coupon = code;
    }

    public double discount() {
        double sub = subtotal();
        if ("SAVE10".equals(coupon)) return Math.min(sub * 0.10, 500);
        if ("FLAT200".equals(coupon)) return sub >= 1000 ? 200 : 0;
        return 0;
    }

    public double delivery() { return isEmpty() || subtotal() >= 499 ? 0 : 49; }

    public double total() { return subtotal() - discount() + delivery(); }
}
