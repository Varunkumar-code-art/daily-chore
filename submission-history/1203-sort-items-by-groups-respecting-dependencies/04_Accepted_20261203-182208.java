class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] gid = new int[n];
        int total = m;
        for (int i = 0; i < n; i++) {
            gid[i] = group[i] == -1 ? total++ : group[i];
        }

        List<List<Integer>> itemNext = new ArrayList<>();
        List<List<Integer>> groupNext = new ArrayList<>();
        for (int i = 0; i < n; i++) itemNext.add(new ArrayList<>());
        for (int g = 0; g < total; g++) groupNext.add(new ArrayList<>());

        int[] itemIn = new int[n];
        int[] groupIn = new int[total];

        for (int i = 0; i < n; i++) {
            for (int before : beforeItems.get(i)) {
                itemNext.get(before).add(i);
                itemIn[i]++;
                if (gid[before] != gid[i]) {
                    groupNext.get(gid[before]).add(gid[i]);
                    groupIn[gid[i]]++;
                }
            }
        }

        List<Integer> itemOrder = kahn(n, itemNext, itemIn);
        List<Integer> groupOrder = kahn(total, groupNext, groupIn);
        if (itemOrder.size() < n || groupOrder.size() < total) return new int[0];

        List<List<Integer>> buckets = new ArrayList<>();
        for (int g = 0; g < total; g++) buckets.add(new ArrayList<>());
        for (int item : itemOrder) buckets.get(gid[item]).add(item);

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : buckets.get(g)) result[idx++] = item;
        }
        return result;
    }

    private List<Integer> kahn(int count, List<List<Integer>> next, int[] indegree) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) queue.add(i);
        }
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            order.add(cur);
            for (int nxt : next.get(cur)) {
                if (--indegree[nxt] == 0) queue.add(nxt);
            }
        }
        return order;
    }
}