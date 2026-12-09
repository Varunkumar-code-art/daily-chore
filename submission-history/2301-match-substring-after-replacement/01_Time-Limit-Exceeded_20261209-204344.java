class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();

        for (int start = 0; start + m <= n; start++) {
            boolean good = true;

            for (int j = 0; j < m; j++) {
                char want = sub.charAt(j);
                char have = s.charAt(start + j);

                if (want == have) {
                    continue;
                }

                boolean found = false;
                for (char[] pair : mappings) {
                    if (pair[0] == want && pair[1] == have) {
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    good = false;
                    break;
                }
            }

            if (good) {
                return true;
            }
        }
        return false;
    }
}