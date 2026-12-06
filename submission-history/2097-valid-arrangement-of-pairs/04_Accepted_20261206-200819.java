import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int total = pairs.length;
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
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

        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> visitOrder = new ArrayList<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int current = stack.peek();
            Deque<Integer> outgoing = graph.get(current);
            if (outgoing != null && !outgoing.isEmpty()) {
                stack.push(outgoing.poll());
            } else {
                visitOrder.add(stack.pop());
            }
        }

        int[][] answer = new int[total][2];
        int size = visitOrder.size();
        for (int i = 0; i < total; i++) {
            answer[i][0] = visitOrder.get(size - 1 - i);
            answer[i][1] = visitOrder.get(size - 2 - i);
        }
        return answer;
    }
}