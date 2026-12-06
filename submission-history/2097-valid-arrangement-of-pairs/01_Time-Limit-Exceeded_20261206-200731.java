class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int total = pairs.length;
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
        int lastEnd = chain[filled - 1][1];
        for (int i = 0; i < pairs.length; i++) {
            if (!taken[i] && pairs[i][0] == lastEnd) {
                taken[i] = true;
                chain[filled] = pairs[i];
                if (build(pairs, taken, chain, filled + 1)) {
                    return true;
                }
                taken[i] = false;
            }
        }
        return false;
    }
}