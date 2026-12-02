class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (List<Integer> pair : pairs) {
            graph.get(pair.get(0)).add(pair.get(1));
            graph.get(pair.get(1)).add(pair.get(0));
        }

        boolean[] visited = new boolean[n];
        char[] result = new char[n];

        for (int start = 0; start < n; start++) {
            if (visited[start]) continue;

            List<Integer> indices = new ArrayList<>();
            Queue<Integer> queue = new ArrayDeque<>();
            queue.add(start);
            visited[start] = true;

            while (!queue.isEmpty()) {
                int node = queue.poll();
                indices.add(node);
                for (int next : graph.get(node)) {
                    if (!visited[next]) {
                        visited[next] = true;
                        queue.add(next);
                    }
                }
            }

            Collections.sort(indices);
            char[] letters = new char[indices.size()];
            for (int k = 0; k < letters.length; k++) {
                letters[k] = s.charAt(indices.get(k));
            }
            Arrays.sort(letters);
            for (int k = 0; k < letters.length; k++) {
                result[indices.get(k)] = letters[k];
            }
        }
        return new String(result);
    }
}