class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int maxFactor = 1500;
        int[] factorCount = new int[maxFactor + 1];
        int cheapest = Integer.MAX_VALUE;

        for (int[] item : items) {
            factorCount[item[0]]++;
            cheapest = Math.min(cheapest, item[1]);
        }

        int[] divisibleCount = new int[maxFactor + 1];
        for (int factor = 1; factor <= maxFactor; factor++) {
            for (int multiple = factor; multiple <= maxFactor; multiple += factor) {
                divisibleCount[factor] += factorCount[multiple];
            }
        }

        int[] dp = new int[budget + 1];
        for (int money = 0; money <= budget; money++) {
            dp[money] = money / cheapest;
        }

        for (int[] item : items) {
            int price = item[1];
            int gain = divisibleCount[item[0]];
            for (int money = budget; money >= price; money--) {
                dp[money] = Math.max(dp[money], dp[money - price] + gain);
            }
        }
        return dp[budget];
    }
}