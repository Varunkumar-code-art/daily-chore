class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] order = new int[n];
        boolean[] used = new boolean[n];
        boolean[] groupStarted = new boolean[m];
        if (place(0, n, group, beforeItems, order, used, groupStarted)) {
            return order;
        }
        return new int[0];
    }

    private boolean place(int pos, int n, int[] group, List<List<Integer>> beforeItems,
                          int[] order, boolean[] used, boolean[] groupStarted) {
        if (pos == n) return true;
        int lastGroup = pos == 0 ? -1 : group[order[pos - 1]];

        for (int item = 0; item < n; item++) {
            if (used[item]) continue;

            boolean ready = true;
            for (int before : beforeItems.get(item)) {
                if (!used[before]) {
                    ready = false;
                    break;
                }
            }
            if (!ready) continue;

            int g = group[item];
            if (g != -1 && groupStarted[g] && lastGroup != g) continue;

            boolean openedNow = false;
            if (g != -1 && !groupStarted[g]) {
                groupStarted[g] = true;
                openedNow = true;
            }

            used[item] = true;
            order[pos] = item;
            if (place(pos + 1, n, group, beforeItems, order, used,