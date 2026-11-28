import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freeSlots = new int[n];
        int cheapest = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            cheapest = Math.min(cheapest, items[i][1]);
            for (int j = 0; j < n; j++) {
                if (i != j && items[j][0] % items[i][0] == 0) {
                    freeSlots[i]++;
                }
            }
        }

        List<Integer> deals = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int usable = Math.min(freeSlots[i], budget / items[i][1]);
            for (int k = 0; k < usable; k++) {
                deals.add(items[i][1]);
            }
        }
        Collections.sort(deals);

        long best = budget / cheapest;
        long spent = 0;
        for (int k = 0; k < deals.size(); k++) {
            spent += deals.get(k);
            if (spent > budget) {
                break;
            }
            long total = 2L * (k + 1) + (budget - spent) / cheapest;
            best = Math.max(best, total);
        }
        return (int) best;
    }
}