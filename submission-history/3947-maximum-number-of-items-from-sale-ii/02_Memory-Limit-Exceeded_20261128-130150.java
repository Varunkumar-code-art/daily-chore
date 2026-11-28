class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freeSlots = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && items[j][0] % items[i][0] == 0) {
                    freeSlots[i]++;
                }
            }
        }

        int[] dp = new int[budget + 1];

        for (int i = 0; i < n; i++) {
            int price = items[i][1];
            int usable = Math.min(freeSlots[i], budget / price);
            for (int k = 0; k < usable; k++) {
                for (int money = budget; money >= price; money--) {
                    dp[money] = Math.max(dp[money], dp[money - price] + 2);
                }
            }
        }

        for (int i = 0; i < n; i++) {
            int price = items[i][1];
            for (int money = price; money <= budget; money++) {
                dp[money] = Math.max(dp[money], dp[money - price] + 1);
            }
        }

        return dp[budget];
    }
}