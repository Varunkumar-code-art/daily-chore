class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] table = new boolean[128][128];
        for (char[] pair : mappings) {
            table[pair[0]][pair[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int start = 0; start + m <= n; start++) {
            int j = 0;
            while (j < m) {
                char want = sub.charAt(j);
                char have = s.charAt(start + j);
                if (want != have && !table[want][have]) {
                    break;
                }
                j++;
            }
            if (j == m) {
                return true;
            }
        }
        return false;
    }
}