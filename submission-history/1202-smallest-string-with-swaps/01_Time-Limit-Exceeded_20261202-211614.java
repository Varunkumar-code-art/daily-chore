class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        Set<String> seen = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        queue.add(s);
        seen.add(s);
        String best = s;

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (current.compareTo(best) < 0) {
                best = current;
            }
            for (List<Integer> pair : pairs) {
                char[] arr = current.toCharArray();
                int a = pair.get(0);
                int b = pair.get(1);
                char temp = arr[a];
                arr[a] = arr[b];
                arr[b] = temp;
                String next = new String(arr);
                if (seen.add(next)) {
                    queue.add(next);
                }
            }
        }
        return best;
    }
}