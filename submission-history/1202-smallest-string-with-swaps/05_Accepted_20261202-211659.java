class Solution {
    private int[] parent;
    private int[] rank;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) return;
        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        int[] head = new int[n];
        int[] next = new int[n];
        Arrays.fill(head, -1);
        for (int i = n - 1; i >= 0; i--) {
            int root = find(i);
            next[i] = head[root];
            head[root] = i;
        }

        char[] chars = s.toCharArray();
        char[] result = new char[n];
        int[] count = new int[26];

        for (int root = 0; root < n; root++) {
            if (head[root] == -1) continue;

            Arrays.fill(count, 0);
            for (int i = head[root]; i != -1; i = next[i]) {
                count[chars[i] - 'a']++;
            }

            int letter = 0;
            for (int i = head[root]; i != -1; i = next[i]) {
                while (count[letter] == 0) {
                    letter++;
                }
                result[i] = (char) ('a' + letter);
                count[letter]--;
            }
        }
        return new String(result);
    }
}