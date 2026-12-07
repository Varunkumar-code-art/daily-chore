class Solution {
    private static final int IMPOSSIBLE = 1_000_000;
    private Integer[][] memo;

    public int minimumBuckets(String hamsters) {
        memo = new Integer[hamsters.length()][3];
        int answer = solve(hamsters, 0, 1);
        return answer >= IMPOSSIBLE ? -1 : answer;
    }

    private int solve(String hamsters, int spot, int state) {
        if (spot == hamsters.length()) {
            return state == 2 ? IMPOSSIBLE : 0;
        }
        if (memo[spot][state] != null) {
            return memo[spot][state];
        }

        int best = IMPOSSIBLE;

        if (hamsters.charAt(spot) == 'H') {
            if (state != 2) {
                best = solve(hamsters, spot + 1, state == 0 ? 1 : 2);
            }
        } else {
            best = 1 + solve(hamsters, spot + 1, 0);
            if (state != 2) {
                best = Math.min(best, solve(hamsters, spot + 1, 1));
            }
        }

        return memo[spot][state] = best;
    }
}