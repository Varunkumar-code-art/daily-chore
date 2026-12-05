class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s);
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int i = 0; i + 1 < sb.length(); i++) {
                if (ok(sb.charAt(i), sb.charAt(i + 1))) {
                    sb.delete(i, i + 2);
                    changed = true;
                    break;   // restart from the leftmost position
                }
            }
        }
        return sb.toString();
    }

    private boolean ok(char a, char b) {
        int d = Math.abs(a - b);
        return d == 1 || d == 25;
    }
}