
import java.util.*;

class Cashier {

    int n;
    int discount;
    int count = 0;
    HashMap<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {

        this.n = n;
        this.discount = discount;

        priceMap = new HashMap<>();

        // Store product ID and price
        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        double total = 0;

        // Calculate total bill
        for (int i = 0; i < product.length; i++) {
            total += priceMap.get(product[i]) * amount[i];
        }

        count++;

        // Apply discount to every nth customer
        if (count % n == 0) {
            total = total - (total * discount / 100.0);
        }

        return total;
    }
}
