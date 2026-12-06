import java.util.*;

class Solution {
    private Map<Integer, Deque<Integer>> graph = new HashMap<>();
    private List<int[]> route = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> balance = new HashMap<>();

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            balance.merge(p[0], 1, Integer::sum);
            balance.merge(p[1], -1, Integer::sum);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : balance.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        walk(start);
        Collections.reverse(route);
        return route.toArray(new int[0][]);
    }

    private void walk(int node) {
        Deque<Integer> next = graph.get(node);
        while (next != null && !next.isEmpty()) {
            int to = next.poll();
            walk(to);
            route.add(new int[]{node, to});
        }
    }
}