import java.util.*;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> canBecome = new HashMap<>();
        for (char[] pair : mappings) {
            canBecome.computeIfAbsent(pair[0], x -> new HashSet<>()).add(pair[1]);
        }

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

                Set<Character> options = canBecome.get(want);
                if (options == null || !options.contains(have)) {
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