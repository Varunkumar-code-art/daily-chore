class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        long low = 1, high = 2_000_000_000L;
        while (low < high) {
            long mid = low + (high - low) / 2;
            long total = mid / a + mid / b + mid / c
                    - mid / ab - mid / bc - mid / ac
                    + mid / abc;
            if (total >= n) {
                high = mid;
            } else {
                low = mid + 1;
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