class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] gid = new int[n];
        int total = m;
        for (int i = 0; i < n; i++) {
            gid[i] = group[i] == -1 ? total++ : group[i];
        }

        List<List<Integer>> members = new ArrayList<>();
        for (int g = 0; g < total; g++) members.add(new ArrayList<>());
        for (int i = 0; i < n; i++) members.get(gid[i]).add(i);

        boolean[] placed = new boolean[n];
        boolean[] groupDone = new boolean[total];
        int[] result = new int[n];
        int filled = 0;

        boolean progress = true;
        while (progress) {
            progress = false;
            for (int g = 0; g < total; g++) {
                if (groupDone[g]) continue;

                boolean groupReady = true;
                for (int item : members.get(g)) {
                    for (int before : beforeItems.get(item)) {
                        if (gid[before] != g && !placed[before]) {
                            groupReady = false;
                        }
                    }
                }
                if (!groupReady) continue;

                int remaining = members.get(g).size();
                while (remaining > 0) {
                    boolean moved = false;
                    for (int item : members.get(g)) {
                        if (placed[item]) continue;
                        boolean ok = true;
                        for (int before : beforeItems.get(item)) {
                            if (!placed[before]) {
                                ok = false;
                                break;
                            }
                        }
                        if (ok) {
                            placed[item] = true;
                            result[filled++] = item;
                            remaining--;
                            moved = true;
                        }
                    }
                    if (!moved) return new int[0];
                }
                groupDone[g] = true;
                progress = true;
            }
        }
        return filled == n ? result : new int[0];
    }
}