
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int[] freq = new int[n + 1];
        int[] divisible = new int[n + 1];

        int minPrice = Integer.MAX_VALUE;

        // Step 1: Count frequency of factors
        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        // Step 2: Count all multiples of each factor
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += i) {
                divisible[i] += freq[j];
            }
        }

        // Step 3: Sort items by price
        Arrays.sort(items, (a, b) -> 
            Integer.compare(a[1], b[1])
        );

        long ans = 0;
        long remaining = budget;

        // Step 4: Greedily buy items that give free items
        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            // No benefit if price exceeds twice cheapest price
            if (price > 2L * minPrice) {
                break;
            }

            // Number of possible free items
            int gain = divisible[factor] - 1;

            if (gain <= 0) {
                continue;
            }

            // Buy as many bonus copies as possible
            long take = Math.min(
                (long) gain,
                remaining / price
            );

            ans += 2 * take;
            remaining -= take * price;
        }

        // Step 5: Spend remaining budget on cheapest item
        ans += remaining / minPrice;

        return (int) ans;
    }
}
