class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int impossible = 1_000_000;
        int[][] cost = new int[n + 1][3];
        cost[n][2] = impossible;

        for (int i = n - 1; i >= 0; i--) {
            for (int state = 0; state < 3; state++) {
                int best = impossible;

                if (hamsters.charAt(i) == 'H') {
                    if (state != 2) {
                        best = cost[i + 1][state == 0 ? 1 : 2];
                    }
                } else {
                    best = 1 + cost[i + 1][0];
                    if (state != 2) {
                        best = Math.min(best, cost[i + 1][1]);
                    }
                }

                cost[i][state] = best;
            }
        }

        return cost[0][1] >= impossible ? -1 : cost[0][1];
    }
}