class Solution {
    public int minimumBuckets(String hamsters) {
        char[] street = hamsters.toCharArray();
        int last = street.length - 1;
        int buckets = 0;

        for (int i = 0; i <= last; i++) {
            if (street[i] == 'H') {
                if (i < last && street[i + 1] == '.') {
                    buckets++;
                    i += 2;
                } else if (i > 0 && street[i - 1] == '.') {
                    buckets++;
                } else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}