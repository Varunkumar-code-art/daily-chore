class Solution {
    public int minimumBuckets(String hamsters) {
        char[] street = hamsters.toCharArray();
        int best = tryAll(street, 0, 0);
        return best == Integer.MAX_VALUE ? -1 : best;
    }

    private int tryAll(char[] street, int spot, int used) {
        if (spot == street.length) {
            return everyoneFed(street) ? used : Integer.MAX_VALUE;
        }

        int best = tryAll(street, spot + 1, used);

        if (street[spot] == '.') {
            street[spot] = 'B';
            best = Math.min(best, tryAll(street, spot + 1, used + 1));
            street[spot] = '.';
        }

        return best;
    }

    private boolean everyoneFed(char[] street) {
        for (int i = 0; i < street.length; i++) {
            if (street[i] == 'H') {
                boolean left = i > 0 && street[i - 1] == 'B';
                boolean right = i + 1 < street.length && street[i + 1] == 'B';
                if (!left && !right) {
                    return false;
                }
            }
        }
        return true;
    }
}