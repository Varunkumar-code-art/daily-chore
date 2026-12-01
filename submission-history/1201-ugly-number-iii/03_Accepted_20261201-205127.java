class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1, high = 2_000_000_000L;
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (countUpTo(mid, a, b, c) >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return (int) low;
    }

    private long countUpTo(long limit, long a, long b, long c) {
        return limit / a + limit / b + limit / c
                - limit / lcm(a, b)
                - limit / lcm(b, c)
                - limit / lcm(a, c)
                + limit / lcm(lcm(a, b), c);
    }

    private long gcd(long p, long q) {
        return q == 0 ? p : gcd(q, p % q);
    }

    private long lcm(long p, long q) {
        return p / gcd(p, q) * q;
    }
}