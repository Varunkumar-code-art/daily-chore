class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] gid = new int[n];
        int total = m;
        for (int i = 0; i < n; i++) {
            gid[i] = group[i] == -1 ? total++ : group[i];
        }

        int[] itemStart = new int[n + 1];
        int[] groupStart = new int[total + 1];
        int[] itemIn = new int[n];
        int[] groupIn = new int[total];

        for (int i = 0; i < n; i++) {
            for (int before : beforeItems.get(i)) {
                itemStart[before + 1]++;
                itemIn[i]++;
                if (gid[before] != gid[i]) {
                    groupStart[gid[before] + 1]++;
                    groupIn[gid[i]]++;
                }
            }
        }

        for (int i = 0; i < n; i++) itemStart[i + 1] += itemStart[i];
        for (int g = 0; g < total; g++) groupStart[g + 1] += groupStart[g];

        int[] itemAdj = new int[itemStart[n]];
        int[] groupAdj = new int[groupStart[total]];
        int[] itemFill = Arrays.copyOf(itemStart, n);
        int[] groupFill = Arrays.copyOf(groupStart, total);

        for (int i = 0; i < n; i++) {
            for (int before : beforeItems.get(i)) {
                itemAdj[itemFill[before]++] = i;
                if (gid[before] != gid[i]) {
                    groupAdj[groupFill[gid[before]]++] = gid[i];
                }
            }
        }

        int[] itemOrder = topoOrder(n, itemStart, itemAdj, itemIn);
        int[] groupOrder = topoOrder(total, groupStart, groupAdj, groupIn);
        if (itemOrder == null || groupOrder == null) return new int[0];

        int[] groupSize = new int[total];
        for (int i = 0; i < n; i++) groupSize[gid[i]]++;

        int[] offset = new int[total];
        int running = 0;
        for (int g : groupOrder) {
            offset[g] = running;
            running += groupSize[g];
        }

        int[] result = new int[n];
        for (int item : itemOrder) {
            result[offset[gid[item]]++] = item;
        }
        return result;
    }

    private int[] topoOrder(int count, int[] start, int[] adj, int[] indegree) {
        int[] queue = new int[count];
        int head = 0, tail = 0;
        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) queue[tail++] = i;
        }
        while (head < tail) {
            int cur = queue[head++];
            for (int e = start[cur]; e < start[cur + 1]; e++) {
                int nxt = adj[e];
                if (--indegree[nxt] == 0) queue[tail++] = nxt;
            }
        }
        return tail == count ? queue : null;
    }
}