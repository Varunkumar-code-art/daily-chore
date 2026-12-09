class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        int words = (n + 63) >>> 6;

        boolean[][] ok = new boolean[128][128];
        for (int c = 0; c < 128; c++) {
            ok[c][c] = true;
        }
        for (char[] pair : mappings) {
            ok[pair[0]][pair[1]] = true;
        }

        long[][] where = new long[128][words];
        for (int i = 0; i < n; i++) {
            where[s.charAt(i)][i >>> 6] |= 1L << (i & 63);
        }

        long[] alive = new long[words];
        for (int i = 0; i + m <= n; i++) {
            alive[i >>> 6] |= 1L << (i & 63);
        }

        long[][] fits = new long[128][];

        for (int j = 0; j < m; j++) {
            char c = sub.charAt(j);

            if (fits[c] == null) {
                long[] merged = new long[words];
                for (int d = 0; d < 128; d++) {
                    if (ok[c][d]) {
                        for (int w = 0; w < words; w++) {
                            merged[w] |= where[d][w];
                        }
                    }
                }
                fits[c] = merged;
            }

            long[] f = fits[c];
            int wordShift = j >>> 6;
            int bitShift = j & 63;

            for (int w = 0; w < words; w++) {
                int src = w + wordShift;
                long v = 0;
                if (src < words) {
                    v = f[src] >>> bitShift;
                    if (bitShift != 0 && src + 1 < words) {
                        v |= f[src + 1] << (64 - bitShift);
                    }
                }
                alive[w] &= v;
            }
        }

        for (long w : alive) {
            if (w != 0) {
                return true;
            }
        }
        return false;
    }
}