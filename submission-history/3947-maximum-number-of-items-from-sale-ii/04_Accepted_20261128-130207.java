import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] factorCount = new int[n + 1];
        long cheapest = Long.MAX_VALUE;
        for (int[] item : items) {
            factorCount[item[0]]++;
            cheapest = Math.min(cheapest, item[1]);
        }

        int[] multiples = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            for (int m = f; m <= n; m += f) {
                multiples[f] += factorCount[m];
            }
        }

        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(items[a][1], items[b][1]));

        long remaining = budget;
        long taken = 0;
        long best = budget / cheapest;

        for (int idx : order) {
            long price = items[idx][1];
            long slots = multiples[items[idx][0]] - 1;
            long affordable = Math.min(slots, remaining / price);
            remaining -= affordable * price;
            taken += affordable;
            best = Math.max(best, 2 * taken + remaining / cheapest);
            if (affordable < slots) {
                break;
            }
        }
        return (int) best;
    }
}