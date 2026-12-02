class Solution {
    private List<List<Integer>> graph;
    private boolean[] visited;
    private String str;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        str = s;
        graph = new ArrayList<>();
        visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (List<Integer> pair : pairs) {
            graph.get(pair.get(0)).add(pair.get(1));
            graph.get(pair.get(1)).add(pair.get(0));
        }

        char[] result = new char[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                List<Integer> indices = new ArrayList<>();
                dfs(i, indices);
                Collections.sort(indices);
                char[] letters = new char[indices.size()];
                for (int k = 0; k < indices.size(); k++) {
                    letters[k] = str.charAt(indices.get(k));
                }
                Arrays.sort(letters);
                for (int k = 0; k < indices.size(); k++) {
                    result[indices.get(k)] = letters[k];
                }
            }
        }
        return new String(result);
    }

    private void dfs(int node, List<Integer> indices) {
        visited[node] = true;
        indices.add(node);
        for (int next : graph.get(node)) {
            if (!visited[next]) {
                dfs(next, indices);
            }
        }
    }
}