class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j == n - i - 1 && s.charAt(i) == s.charAt(j)) {
                    return i;
                }
            }
        }
        return -1;
    }
}