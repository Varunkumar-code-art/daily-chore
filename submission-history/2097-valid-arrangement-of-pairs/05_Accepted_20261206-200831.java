import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int total = pairs.length;
        Map<Integer, Integer> idOf = new HashMap<>(total * 2);
        int[] original = new int[total * 2];
        int[] from = new int[total];
        int[] dest = new int[total];
        int count = 0;

        for (int i = 0; i < total; i++) {
            Integer a = idOf.get(pairs[i][0]);
            if (a == null) {
                a = count;
                idOf.put(pairs[i][0], count);
                original[count++] = pairs[i][0];
            }
            Integer b = idOf.get(pairs[i][1]);
            if (b == null) {
                b = count;
                idOf.put(pairs[i][1], count);
                original[count++] = pairs[i][1];
            }
            from[i] = a;
            dest[i] = b;
        }

        int[] head = new int[count];
        Arrays.fill(head, -1);
        int[] nxt = new int[total];
        int[] balance = new int[count];

        for (int i = 0; i < total; i++) {
            nxt[i] = head[from[i]];
            head[from[i]] = i;
            balance[from[i]]++;
            balance[dest[i]]--;
        }

        int start = from[0];
        for (int v = 0; v < count; v++) {
            if (balance[v] == 1) {
                start = v;
                break;
            }
        }

        int[] nodeStack = new int[total + 1];
        int[] edgeStack = new int[total + 1];
        int top = 0;
        nodeStack[top] = start;
        edgeStack[top] = -1;
        top++;

        int[][] answer = new int[total][2];
        int pos = total - 1;

        while (top > 0) {
            int node = nodeStack[top - 1];
            int edge = head[node];
            if (edge != -1) {
                head[node] = nxt[edge];
                nodeStack[top] = dest[edge];
                edgeStack[top] = edge;
                top++;
            } else {
                top--;
                int used = edgeStack[top];
                if (used != -1) {
                    answer[pos][0] = original[from[used]];
                    answer[pos][1] = original[dest[used]];
                    pos--;
                }
            }
        }
        return answer;
    }
}