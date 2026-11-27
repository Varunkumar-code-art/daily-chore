class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int maxFactor = 0;
        int cheapest = Integer.MAX_VALUE;
        for (int[] item : items) {
            if (item[0] > maxFactor) maxFactor = item[0];
            if (item[1] < cheapest) cheapest = item[1];
        }

        int[] factorCount = new int[maxFactor + 1];
        for (int[] item : items) {
            factorCount[item[0]]++;
        }

        int[] divisibleCount = new int[maxFactor + 1];
        for (int factor = 1; factor <= maxFactor; factor++) {
            if (factorCount[factor] == 0) continue;
            int total = 0;
            for (int multiple = factor; multiple <= maxFactor; multiple += factor) {
                total += factorCount[multiple];
            }
            divisibleCount[factor] = total;
        }

        int[] dp = new int[budget + 1];
        for (int money = 0; money <= budget; money++) {
            dp[money] = money / cheapest;
        }

        for (int[] item : items) {
            int price = item[1];
            int gain = divisibleCount[item[0]];
            if (price > budget || gain <= price / cheapest) continue;
            for (int money = budget; money >= price; money--) {
                int candidate = dp[money - price] + gain;
                if (candidate > dp[money]) dp[money] = candidate;
            }
        }
        return dp[budget];
    }
}