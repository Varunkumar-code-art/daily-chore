class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        long smallest = Math.min(a, Math.min(b, c));
        long low = smallest;
        long high = Math.min((long) n * smallest, 2_000_000_000L);

        while (low < high) {
            long mid = low + ((high - low) >> 1);
            long total = mid / a + mid / b + mid / c
                    - mid / ab - mid / bc - mid / ac
                    + mid / abc;
            if (total < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return (int) low;
    }

    private long gcd(long p, long q) {
        while (q != 0) {
            long temp = p % q;
            p = q;
            q = temp;
        }
        return p;
    }

    private long lcm(long p, long q) {
        return p / gcd(p, q) * q;
    }
}