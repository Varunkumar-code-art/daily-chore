class Solution {
    private int[][] items;
    private int budget;
    private int best;

    public int maximumSaleItems(int[][] items, int budget) {
        this.items = items;
        this.budget = budget;
        this.best = 0;
        explore(0, 0, new int[items.length]);
        return best;
    }

    private void explore(int index, int spent, int[] copies) {
        if (index == items.length) {
            best = Math.max(best, countTotal(copies));
            return;
        }
        int price = items[index][1];
        for (int count = 0; spent + count * price <= budget; count++) {
            copies[index] = count;
            explore(index + 1, spent + count * price, copies);
        }
        copies[index] = 0;
    }

    private int countTotal(int[] copies) {
        int total = 0;
        for (int i = 0; i < items.length; i++) {
            total += copies[i];
            if (copies[i] == 0) continue;
            for (int j = 0; j < items.length; j++) {
                if (j != i && items[j][0] % items[i][0] == 0) {
                    total++;
                }
            }
        }
        return total;
    }
}