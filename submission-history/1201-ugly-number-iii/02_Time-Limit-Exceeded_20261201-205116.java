class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long x = a, y = b, z = c;
        long last = 0;
        for (int i = 0; i < n; i++) {
            last = Math.min(x, Math.min(y, z));
            if (x == last) x += a;
            if (y == last) y += b;
            if (z == last) z += c;
        }
        return (int) last;
    }
}