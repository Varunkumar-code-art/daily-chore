class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        int found = 0;
        long num = 0;
        while (found < n) {
            num++;
            if (num % a == 0 || num % b == 0 || num % c == 0) {
                found++;
            }
        }
        return (int) num;
    }
}