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

        long[] keys = new long[n];
        for (int i = 0; i < n; i++) {
            keys[i] = ((long) items[i][1] << 17) | i;
        }
        Arrays.sort(keys);

        long remaining = budget;
        long total = 0;

        for (long key : keys) {
            int idx = (int) (key & 131071);
            long price = key >> 17;
            if (price > 2 * cheapest) {
                break;
            }
            long slots = multiples[items[idx][0]] - 1;
            if (slots == 0) {
                continue;
            }
            long bought = Math.min(slots, remaining / price);
            if (bought == 0) {
                break;
            }
            remaining -= bought * price;
            total += bought * 2;
            if (bought < slots) {
                break;
            }
        }

        total += remaining / cheapest;
        return (int) total;
    }
}