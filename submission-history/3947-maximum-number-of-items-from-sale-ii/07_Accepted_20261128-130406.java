import java.util.Arrays;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] count = new int[n + 1];
        int cheapest = Integer.MAX_VALUE;
        for (int[] item : items) {
            count[item[0]]++;
            if (item[1] < cheapest) {
                cheapest = item[1];
            }
        }

        int[] freeSlots = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            if (count[f] == 0) {
                continue;
            }
            int sum = 0;
            for (int k = f; k <= n; k += f) {
                sum += count[k];
            }
            freeSlots[f] = sum - 1;
        }

        long limit = 2L * cheapest;
        long[] keys = new long[n];
        int size = 0;
        for (int[] item : items) {
            if (item[1] < limit) {
                int slots = freeSlots[item[0]];
                if (slots > 0) {
                    keys[size++] = ((long) item[1] << 17) | slots;
                }
            }
        }

        if (size == 0) {
            return budget / cheapest;
        }

        if (size < 512) {
            Arrays.sort(keys, 0, size);
        } else {
            long[] src = keys;
            long[] dst = new long[size];
            for (int shift = 17; shift < 50; shift += 11) {
                int[] bucket = new int[2049];
                for (int i = 0; i < size; i++) {
                    bucket[(int) ((src[i] >>> shift) & 2047) + 1]++;
                }
                for (int b = 0; b < 2048; b++) {
                    bucket[b + 1] += bucket[b];
                }
                for (int i = 0; i < size; i++) {
                    dst[bucket[(int) ((src[i] >>> shift) & 2047)]++] = src[i];
                }
                long[] swap = src;
                src = dst;
                dst = swap;
            }
            keys = src;
        }

        long remaining = budget;
        long total = 0;
        for (int i = 0; i < size; i++) {
            long price = keys[i] >> 17;
            long slots = keys[i] & 131071;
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

        return (int) (total + remaining / cheapest);
    }
}