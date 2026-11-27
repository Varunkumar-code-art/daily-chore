import java.util.Arrays;

class Solution {
    private int[] price;
    private int[] value;
    private int cheapest;
    private int[][] memo;

    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        price = new int[n];
        value = new int[n];
        cheapest = Integer.MAX_VALUE;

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

        memo = new int[n][budget + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return solve(0, budget);
    }

    private int solve(int index, int remaining) {
        if (index == price.length) {
            return remaining / cheapest;
        }
        if (memo[index][remaining] != -1) {
            return memo[index][remaining];
        }
        int result = solve(index + 1, remaining);
        if (price[index] <= remaining) {
            result = Math.max(result, value[index] + solve(index + 1, remaining - price[index]));
        }
        memo[index][remaining] = result;
        return result;
    }
}