class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        char[] big = s.toCharArray();
        char[] small = sub.toCharArray();
        int n = big.length;
        int m = small.length;

        boolean[] allowed = new boolean[128 * 128];
        for (int i = 0; i < 128; i++) {
            allowed[i * 128 + i] = true;
        }
        for (char[] pair : mappings) {
            allowed[pair[0] * 128 + pair[1]] = true;
        }

        for (int start = 0; start + m <= n; start++) {
            int j = m - 1;
            while (j >= 0 && allowed[small[j] * 128 + big[start + j]]) {
                j--;
            }
            if (j < 0) {
                return true;
            }
        }
        return false;
    }
}