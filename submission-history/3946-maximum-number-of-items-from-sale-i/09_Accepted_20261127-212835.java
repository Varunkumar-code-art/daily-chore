class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] price = new int[n];
        int[] value = new int[n];
        int cheapest = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            price[i] = items[i][1];
            cheapest = Math.min(cheapest, price[i]);
            int free = 0;
            for (int j = 0; j < n; j++) {
                if (j != i && items[j][0] % items[i][0] == 0) {
                    free++;
                }
            }
            value[i] = 1 + free;
        }

        int[][] dp = new int[n + 1][budget + 1];
        for (int money = 0; money <= budget; money++) {
            dp[n][money] = money / cheapest;
        }

        for (int i = n - 1; i >= 0; i--) {
            for (int money = 0; money <= budget; money++) {
                dp[i][money] = dp[i + 1][money];
                if (price[i] <= money) {
                    dp[i][money] = Math.max(dp[i][money], value[i] + dp[i + 1][money - price[i]]);
                }
            }
        }
        return dp[0][budget];
    }
}