class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] gid = new int[n];
        int total = m;
        for (int i = 0; i < n; i++) {
            gid[i] = group[i] == -1 ? total++ : group[i];
        }

        List<List<Integer>> itemNext = new ArrayList<>();
        List<List<Integer>> groupNext = new ArrayList<>();
        List<List<Integer>> members = new ArrayList<>();
        for (int i = 0; i < n; i++) itemNext.add(new ArrayList<>());
        for (int g = 0; g < total; g++) {
            groupNext.add(new ArrayList<>());
            members.add(new ArrayList<>());
        }

        int[] itemIn = new int[n];
        int[] groupIn = new int[total];

        for (int i = 0; i < n; i++) {
            members.get(gid[i]).add(i);
            for (int before : beforeItems.get(i)) {
                if (gid[before] == gid[i]) {
                    itemNext.get(before).add(i);
                    itemIn[i]++;
                } else {
                    groupNext.get(gid[before]).add(gid[i]);
                    groupIn[gid[i]]++;
                }
            }
        }

        List<Integer> allGroups = new ArrayList<>();
        for (int g = 0; g < total; g++) allGroups.add(g);

        List<Integer> groupOrder = topoSort(groupNext, groupIn, allGroups);
        if (groupOrder == null) return new int[0];

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> sortedItems = topoSort(itemNext, itemIn, members.get(g));
            if (sortedItems == null) return new int[0];
            for (int item : sortedItems) result[idx++] = item;
        }
        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> next, int[] indegree, List<Integer> nodes) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int node : nodes) {
            if (indegree[node] == 0) queue.add(node);
        }
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            order.add(cur);
            for (int nxt : next.get(cur)) {
                if (--indegree[nxt] == 0) queue.add(nxt);
            }
        }
        return order.size() == nodes.size() ? order : null;
    }
}