import java.util.*;

class Solution {
    private Map<Integer, List<Integer>> startsAt = new HashMap<>();

    public int[][] validArrangement(int[][] pairs) {
        int total = pairs.length;
        for (int i = 0; i < total; i++) {
            startsAt.computeIfAbsent(pairs[i][0], k -> new ArrayList<>()).add(i);
        }

        boolean[] taken = new boolean[total];
        int[][] chain = new int[total][];

        for (int i = 0; i < total; i++) {
            taken[i] = true;
            chain[0] = pairs[i];
            if (build(pairs, taken, chain, 1)) {
                return chain;
            }
            taken[i] = false;
        }
        return new int[0][];
    }

    private boolean build(int[][] pairs, boolean[] taken, int[][] chain, int filled) {
        if (filled == pairs.length) {
            return true;
        }
        List<Integer> options = startsAt.get(chain[filled - 1][1]);
        if (options == null) {
            return false;
        }
        for (int idx : options) {
            if (!taken[idx]) {
                taken[idx] = true;
                chain[filled] = pairs[idx];
                if (build(pairs, taken, chain, filled + 1)) {
                    return true;
                }
                taken[idx] = false;
            }
        }
        return false;
    }
}