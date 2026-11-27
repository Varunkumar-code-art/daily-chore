class Solution {
    private int[][] items;
    private int budget;
    private int cheapest;
    private int best;

    public int maximumSaleItems(int[][] items, int budget) {
        this.items = items;
        this.budget = budget;
        this.best = 0;
        this.cheapest = Integer.MAX_VALUE;
        for (int[] item : items) {
            cheapest = Math.min(cheapest, item[1]);
        }
        search(0, 0, new boolean[items.length]);
        return best;
    }

    private void search(int index, int spent, boolean[] chosen) {
        if (index == items.length) {
            best = Math.max(best, evaluate(chosen, spent));
            return;
        }
        search(index + 1, spent, chosen);
        if (spent + items[index][1] <= budget) {
            chosen[index] = true;
            search(index + 1, spent + items[index][1], chosen);
            chosen[index] = false;
        }
    }

    private int evaluate(boolean[] chosen, int spent) {
        int total = (budget - spent) / cheapest;
        for (int i = 0; i < items.length; i++) {
            if (!chosen[i]) continue;
            total++;
            for (int j = 0; j < items.length; j++) {
                if (j != i && items[j][0] % items[i][0] == 0) {
                    total++;
                }
            }
        }
        return total;
    }
}