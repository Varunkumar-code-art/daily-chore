class Solution {
    private int[][] items;
    private int[] freeSlots;

    public int maximumSaleItems(int[][] items, int budget) {
        this.items = items;
        int n = items.length;
        freeSlots = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && items[j][0] % items[i][0] == 0) {
                    freeSlots[i]++;
                }
            }
        }
        return pick(0, budget);
    }

    private int pick(int index, int money) {
        if (index == items.length) {
            return 0;
        }
        int price = items[index][1];
        int best = 0;
        for (int copies = 0; copies <= money / price; copies++) {
            int gained = copies + Math.min(copies, freeSlots[index]);
            best = Math.max(best, gained + pick(index + 1, money - copies * price));
        }
        return best;
    }
}