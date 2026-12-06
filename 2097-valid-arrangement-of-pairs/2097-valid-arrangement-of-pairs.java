class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>(); // out - in

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            degree.merge(p[0], 1, Integer::sum);
            degree.merge(p[1], -1, Integer::sum);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : degree.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey();
                break;
            }
        }

        List<int[]> result = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();
            Deque<Integer> next = graph.get(node);
            if (next != null && !next.isEmpty()) {
                stack.push(next.poll());
            } else {
                stack.pop();
                if (!stack.isEmpty()) {
                    // edge: stack.peek() -> node
                    result.add(new int[]{stack.peek(), node});
                }
            }
        }

        Collections.reverse(result);
        return result.toArray(new int[0][]);
    }
}